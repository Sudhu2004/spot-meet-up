package com.meetupoptimizer.controller;

import com.meetupoptimizer.domain.model.Participant;
import com.meetupoptimizer.domain.model.Recommendation;
import com.meetupoptimizer.domain.model.Room;
import com.meetupoptimizer.domain.model.Vote;
import com.meetupoptimizer.dto.AnalyticsDto;
import com.meetupoptimizer.dto.CreateRoomRequest;
import com.meetupoptimizer.service.AnalyticsService;
import com.meetupoptimizer.service.ParticipantService;
import com.meetupoptimizer.service.RecommendationService;
import com.meetupoptimizer.service.RoomService;
import com.meetupoptimizer.service.VotingService;
import com.meetupoptimizer.util.CookieUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
public class RoomController {

    private static final String ORGANIZER_COOKIE    = "organizer_token";
    private static final String PARTICIPANT_COOKIE  = "participant_token";

    private final RoomService            roomService;
    private final ParticipantService     participantService;
    private final RecommendationService  recommendationService;
    private final AnalyticsService       analyticsService;
    private final VotingService          votingService;

    public RoomController(RoomService roomService,
                          ParticipantService participantService,
                          RecommendationService recommendationService,
                          AnalyticsService analyticsService,
                          VotingService votingService) {
        this.roomService           = roomService;
        this.participantService    = participantService;
        this.recommendationService = recommendationService;
        this.analyticsService      = analyticsService;
        this.votingService         = votingService;
    }

    @GetMapping("/")
    public String home() { return "index"; }

    @GetMapping("/rooms/create")
    public String showCreate(Model model) {
        model.addAttribute("request", new CreateRoomRequest());
        return "room/create";
    }

    @PostMapping("/rooms/create")
    public String createRoom(@Valid @ModelAttribute("request") CreateRoomRequest request,
                             BindingResult result,
                             HttpServletRequest httpRequest,
                             HttpServletResponse response,
                             RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) return "room/create";

        Room room = roomService.createRoom(request);
        CookieUtil.set(response, ORGANIZER_COOKIE, room.getOrganizerToken(), 30 * 24 * 3600);

        // Auto-join organizer as participant using their name (or "Organizer" fallback)
        String organizerName = request.getOrganizerName();
        if (organizerName == null || organizerName.isBlank()) organizerName = "Organizer";
        try {
            Participant organizer = participantService.joinRoom(room.getRoomCode(), organizerName.trim());
            CookieUtil.set(response, PARTICIPANT_COOKIE, organizer.getEditToken(), 30 * 24 * 3600);
        } catch (Exception ignored) {}

        redirectAttrs.addFlashAttribute("room", room);
        return "redirect:/rooms/" + room.getRoomCode() + "/created";
    }

    @GetMapping("/rooms/{roomCode}/created")
    public String roomCreated(@PathVariable String roomCode, Model model, HttpServletRequest request) {
        Room room = roomService.getByCode(roomCode);
        Optional<String> orgToken = CookieUtil.get(request, ORGANIZER_COOKIE);
        model.addAttribute("room", room);
        model.addAttribute("isOrganizer", orgToken.map(room::isOrganizer).orElse(false));
        return "room/created";
    }

    @GetMapping("/rooms/{roomCode}")
    public String dashboard(@PathVariable String roomCode, Model model, HttpServletRequest request) {
        Room room = roomService.getByCode(roomCode);
        List<Participant> participants = participantService.getByRoomId(room.getId());
        AnalyticsDto analytics = analyticsService.compute(participants);

        Optional<String> orgToken  = CookieUtil.get(request, ORGANIZER_COOKIE);
        Optional<String> partToken = CookieUtil.get(request, PARTICIPANT_COOKIE);

        model.addAttribute("room", room);
        model.addAttribute("participants", participants);
        model.addAttribute("analytics", analytics);
        model.addAttribute("isOrganizer", orgToken.map(room::isOrganizer).orElse(false));
        model.addAttribute("hasParticipantToken", partToken.isPresent());

        // Voting context — needed for the Vote tab and modal
        Participant currentParticipant = null;
        List<Vote> existingVotes = List.of();
        if (partToken.isPresent()) {
            try {
                currentParticipant = participantService.getByEditToken(partToken.get());
                if (room.isVoting()) {
                    existingVotes = votingService.getVotesByParticipant(currentParticipant.getId());
                }
            } catch (Exception ignored) {}
        }
        List<Recommendation> voteRecs    = room.isVoting() ? votingService.getRankedRecommendations(roomCode) : List.of();
        Map<Long, Integer>   voteTallies = room.isVoting() ? votingService.getVoteTallies(room.getId())        : Map.of();
        int tallyMax = voteTallies.isEmpty() ? 1 : Collections.max(voteTallies.values());
        List<Long> existingVoteIds = existingVotes.stream()
                .sorted(Comparator.comparingInt(Vote::getRank))
                .map(Vote::getRecommendationId)
                .toList();

        model.addAttribute("voteRecs", voteRecs);
        model.addAttribute("voteTallies", voteTallies);
        model.addAttribute("tallyMax", tallyMax);
        model.addAttribute("currentParticipant", currentParticipant);
        model.addAttribute("existingVoteIds", existingVoteIds);
        model.addAttribute("hasVoted", !existingVotes.isEmpty());

        return "room/dashboard";
    }

    @PostMapping("/rooms/{roomCode}/finalize")
    public String finalizeRoom(@PathVariable String roomCode,
                               HttpServletRequest request,
                               RedirectAttributes redirectAttrs) {
        Optional<String> orgToken = CookieUtil.get(request, ORGANIZER_COOKIE);
        if (orgToken.isEmpty()) {
            redirectAttrs.addFlashAttribute("error", "You are not the organizer of this room");
            return "redirect:/rooms/" + roomCode;
        }
        roomService.finalizeRoom(roomCode, orgToken.get());
        redirectAttrs.addFlashAttribute("success", "Room is now open for voting!");
        return "redirect:/rooms/" + roomCode;
    }
}
