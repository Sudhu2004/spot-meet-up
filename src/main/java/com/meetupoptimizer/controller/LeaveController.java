package com.meetupoptimizer.controller;

import com.meetupoptimizer.domain.model.Participant;
import com.meetupoptimizer.exception.ParticipantNotFoundException;
import com.meetupoptimizer.repository.ParticipantRepository;
import com.meetupoptimizer.service.ParticipantService;
import com.meetupoptimizer.service.RoomService;
import com.meetupoptimizer.util.CookieUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Controller
public class LeaveController {

    private static final String PARTICIPANT_COOKIE = "participant_token";

    private final ParticipantService    participantService;
    private final ParticipantRepository participantRepository;
    private final RoomService           roomService;

    public LeaveController(ParticipantService participantService,
                           ParticipantRepository participantRepository,
                           RoomService roomService) {
        this.participantService    = participantService;
        this.participantRepository = participantRepository;
        this.roomService           = roomService;
    }

    @PostMapping("/rooms/{roomCode}/leave")
    public String leaveRoom(@PathVariable String roomCode,
                            @RequestParam(name = "message", required = false) String message,
                            HttpServletRequest request,
                            HttpServletResponse response,
                            RedirectAttributes redirectAttrs) {
        String token = CookieUtil.get(request, PARTICIPANT_COOKIE).orElse(null);
        if (token == null) return "redirect:/rooms/" + roomCode;

        try {
            Participant p = participantService.getByEditToken(token);
            Long roomId = roomService.getByCode(roomCode).getId();

            if (!p.getRoomId().equals(roomId)) {
                redirectAttrs.addFlashAttribute("error", "You are not in this room.");
                return "redirect:/rooms/" + roomCode;
            }

            String name = p.getName();
            // Soft-leave: mark as left, clear availability + preferences (excluded from engine)
            p.setLeft(true);
            p.setLeaveMessage(message != null ? message.trim() : null);
            p.setLeftAt(LocalDateTime.now());
            p.setAvailabilitySlots(new ArrayList<>());
            p.setPreferences(new ArrayList<>());
            participantRepository.save(p);

            CookieUtil.delete(response, PARTICIPANT_COOKIE);
            String msg = (message != null && !message.isBlank())
                    ? name + " left the group: " + message.trim()
                    : name + " left the group.";
            redirectAttrs.addFlashAttribute("success", msg);
        } catch (ParticipantNotFoundException e) {
            CookieUtil.delete(response, PARTICIPANT_COOKIE);
        }

        return "redirect:/rooms/" + roomCode;
    }
}
