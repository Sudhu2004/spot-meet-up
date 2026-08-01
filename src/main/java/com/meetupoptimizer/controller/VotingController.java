package com.meetupoptimizer.controller;

import com.meetupoptimizer.domain.model.Participant;
import com.meetupoptimizer.domain.model.Recommendation;
import com.meetupoptimizer.domain.model.Room;
import com.meetupoptimizer.domain.model.Vote;
import com.meetupoptimizer.dto.VoteRequest;
import com.meetupoptimizer.exception.ParticipantNotFoundException;
import com.meetupoptimizer.service.ParticipantService;
import com.meetupoptimizer.service.RoomService;
import com.meetupoptimizer.service.VotingService;
import com.meetupoptimizer.util.CookieUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
public class VotingController {

    private final VotingService      votingService;
    private final RoomService        roomService;
    private final ParticipantService participantService;

    public VotingController(VotingService votingService,
                             RoomService roomService,
                             ParticipantService participantService) {
        this.votingService      = votingService;
        this.roomService        = roomService;
        this.participantService = participantService;
    }

    @GetMapping("/rooms/{roomCode}/vote")
    public String votePage(@PathVariable String roomCode,
                           HttpServletRequest request,
                           Model model) {
        Room room = roomService.getByCode(roomCode);
        if (!room.isVoting()) {
            return "redirect:/rooms/" + roomCode;
        }

        Optional<String> tokenOpt = CookieUtil.get(request, "participant_token");
        Participant participant = null;
        List<Vote> existingVotes = List.of();

        if (tokenOpt.isPresent()) {
            try {
                participant   = participantService.getByEditToken(tokenOpt.get());
                existingVotes = votingService.getVotesByParticipant(participant.getId());
            } catch (ParticipantNotFoundException ignored) {}
        }

        List<Recommendation> recommendations = votingService.getRankedRecommendations(roomCode);
        Map<Long, Integer>   tallies         = votingService.getVoteTallies(room.getId());

        model.addAttribute("room", room);
        model.addAttribute("recommendations", recommendations);
        model.addAttribute("participant", participant);
        model.addAttribute("existingVotes", existingVotes);
        model.addAttribute("tallies", tallies);
        return "voting/vote";
    }

    @PostMapping("/rooms/{roomCode}/vote")
    @org.springframework.web.bind.annotation.ResponseBody
    public org.springframework.http.ResponseEntity<String> submitVote(
                             @PathVariable String roomCode,
                             @RequestBody VoteRequest request,
                             HttpServletRequest httpRequest) {
        Optional<String> tokenOpt = CookieUtil.get(httpRequest, "participant_token");
        if (tokenOpt.isEmpty()) {
            return org.springframework.http.ResponseEntity.status(403).body("No participant token");
        }

        Participant participant = participantService.getByEditToken(tokenOpt.get());
        votingService.submitVote(roomCode, participant.getId(), request);
        return org.springframework.http.ResponseEntity.ok("ok");
    }
}
