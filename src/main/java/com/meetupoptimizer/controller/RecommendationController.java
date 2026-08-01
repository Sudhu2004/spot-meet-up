package com.meetupoptimizer.controller;

import com.meetupoptimizer.domain.model.Participant;
import com.meetupoptimizer.domain.model.Recommendation;
import com.meetupoptimizer.domain.model.Room;
import com.meetupoptimizer.dto.AnalyticsDto;
import com.meetupoptimizer.service.AnalyticsService;
import com.meetupoptimizer.service.ParticipantService;
import com.meetupoptimizer.service.RecommendationService;
import com.meetupoptimizer.service.RoomService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class RecommendationController {

    private final RecommendationService recommendationService;
    private final RoomService           roomService;
    private final ParticipantService    participantService;
    private final AnalyticsService      analyticsService;

    public RecommendationController(RecommendationService recommendationService,
                                     RoomService roomService,
                                     ParticipantService participantService,
                                     AnalyticsService analyticsService) {
        this.recommendationService = recommendationService;
        this.roomService           = roomService;
        this.participantService    = participantService;
        this.analyticsService      = analyticsService;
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

    /** Manual trigger for organizer */
    @PostMapping("/rooms/{roomCode}/recommendations/refresh")
    @ResponseBody
    public String manualRefresh(@PathVariable String roomCode) {
        recommendationService.triggerUpdate(roomCode);
        return "ok";
    }
}
