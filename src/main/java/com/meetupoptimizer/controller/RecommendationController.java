package com.meetupoptimizer.controller;

import com.meetupoptimizer.domain.model.Participant;
import com.meetupoptimizer.domain.model.Recommendation;
import com.meetupoptimizer.domain.model.Room;
import com.meetupoptimizer.domain.model.Vote;
import com.meetupoptimizer.dto.AnalyticsDto;
import com.meetupoptimizer.exception.ParticipantNotFoundException;
import com.meetupoptimizer.service.AnalyticsService;
import com.meetupoptimizer.service.ParticipantService;
import com.meetupoptimizer.service.RecommendationService;
import com.meetupoptimizer.service.RoomService;
import com.meetupoptimizer.service.VotingService;
import com.meetupoptimizer.util.CookieUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
public class RecommendationController {

    private final RecommendationService recommendationService;
    private final RoomService           roomService;
    private final ParticipantService    participantService;
    private final AnalyticsService      analyticsService;
    private final VotingService         votingService;

    public RecommendationController(RecommendationService recommendationService,
                                     RoomService roomService,
                                     ParticipantService participantService,
                                     AnalyticsService analyticsService,
                                     VotingService votingService) {
        this.recommendationService = recommendationService;
        this.roomService           = roomService;
        this.participantService    = participantService;
        this.analyticsService      = analyticsService;
        this.votingService         = votingService;
    }

    /** HTMX polling endpoint — returns the recommendations fragment */
    @GetMapping("/rooms/{roomCode}/fragments/recommendations")
    public String recommendationsFragment(@PathVariable String roomCode, Model model) {
        Room room = roomService.getByCode(roomCode);
        List<Recommendation> recommendations = recommendationService.getForRoom(roomCode);
        List<Participant> participants = participantService.getByRoomId(room.getId());
        model.addAttribute("room", room);
        model.addAttribute("recommendations", recommendations);
        model.addAttribute("participantCount", participants.size());
        return "fragments/recommendations :: recommendations";
    }

    /** HTMX polling endpoint — returns the analytics fragment */
    @GetMapping("/rooms/{roomCode}/fragments/analytics")
    public String analyticsFragment(@PathVariable String roomCode, Model model) {
        Room room = roomService.getByCode(roomCode);
        List<Participant> participants = participantService.getByRoomId(room.getId());
        AnalyticsDto analytics = analyticsService.compute(participants);
        model.addAttribute("analytics", analytics);
        model.addAttribute("room", room);
        return "fragments/analytics :: analytics";
    }

    /** HTMX polling endpoint — returns the voting tally fragment */
    @GetMapping("/rooms/{roomCode}/fragments/voting")
    public String votingFragment(@PathVariable String roomCode,
                                  HttpServletRequest request,
                                  Model model) {
        Room room = roomService.getByCode(roomCode);

        List<Recommendation> recommendations = List.of();
        Map<Long, Integer>   tallies         = Map.of();
        int                  tallyMax        = 1;
        boolean              hasParticipant  = false;
        boolean              hasVoted        = false;

        if (room.isVoting()) {
            recommendations = votingService.getRankedRecommendations(roomCode);
            tallies         = votingService.getVoteTallies(room.getId());
            tallyMax        = tallies.isEmpty() ? 1 : Collections.max(tallies.values());

            Optional<String> tokenOpt = CookieUtil.get(request, "participant_token");
            if (tokenOpt.isPresent()) {
                try {
                    Participant participant = participantService.getByEditToken(tokenOpt.get());
                    hasParticipant = true;
                    List<Vote> existingVotes = votingService.getVotesByParticipant(participant.getId());
                    hasVoted = !existingVotes.isEmpty();
                } catch (ParticipantNotFoundException ignored) {}
            }
        }

        model.addAttribute("room", room);
        model.addAttribute("recommendations", recommendations);
        model.addAttribute("tallies", tallies);
        model.addAttribute("tallyMax", tallyMax);
        model.addAttribute("hasParticipant", hasParticipant);
        model.addAttribute("hasVoted", hasVoted);
        return "fragments/voting :: voting";
    }

    /** Manual trigger for organizer */
    @PostMapping("/rooms/{roomCode}/recommendations/refresh")
    @ResponseBody
    public String manualRefresh(@PathVariable String roomCode) {
        recommendationService.triggerUpdate(roomCode);
        return "ok";
    }
}
