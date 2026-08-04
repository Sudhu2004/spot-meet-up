package com.meetupoptimizer.controller;

import com.meetupoptimizer.domain.model.Participant;
import com.meetupoptimizer.domain.model.Room;
import com.meetupoptimizer.dto.*;
import com.meetupoptimizer.exception.ParticipantNotFoundException;
import com.meetupoptimizer.provider.places.Place;
import com.meetupoptimizer.provider.places.PlaceProvider;
import com.meetupoptimizer.service.ParticipantService;
import com.meetupoptimizer.service.RecommendationService;
import com.meetupoptimizer.service.RoomService;
import com.meetupoptimizer.util.CookieUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
public class ParticipantController {

    private static final String PARTICIPANT_COOKIE = "participant_token";

    private final ParticipantService    participantService;
    private final RoomService           roomService;
    private final RecommendationService recommendationService;
    private final PlaceProvider         placeProvider;

    public ParticipantController(ParticipantService participantService,
                                  RoomService roomService,
                                  RecommendationService recommendationService,
                                  PlaceProvider placeProvider) {
        this.participantService    = participantService;
        this.roomService           = roomService;
        this.recommendationService = recommendationService;
        this.placeProvider         = placeProvider;
    }

    @GetMapping("/rooms/{roomCode}/join")
    public String showJoin(@PathVariable String roomCode, Model model,
                           HttpServletRequest request) {
        Room room = roomService.getByCode(roomCode);
        // If already joined this session, redirect to form
        Optional<String> existing = CookieUtil.get(request, PARTICIPANT_COOKIE);
        if (existing.isPresent()) {
            try {
                Participant p = participantService.getByEditToken(existing.get());
                if (p.getRoomId().equals(room.getId())) {
                    return "redirect:/rooms/" + roomCode + "/participate";
                }
            } catch (ParticipantNotFoundException ignored) {}
        }
        model.addAttribute("room", room);
        model.addAttribute("request", new JoinRoomRequest());
        return "room/join";
    }

    @PostMapping("/rooms/{roomCode}/join")
    public String join(@PathVariable String roomCode,
                       @Valid @ModelAttribute("request") JoinRoomRequest request,
                       BindingResult result,
                       HttpServletResponse response,
                       Model model) {
        if (result.hasErrors()) {
            model.addAttribute("room", roomService.getByCode(roomCode));
            return "room/join";
        }
        Participant participant = participantService.joinRoom(roomCode, request.getName());
        CookieUtil.set(response, PARTICIPANT_COOKIE, participant.getEditToken(), 30 * 24 * 3600);
        return "redirect:/rooms/" + roomCode + "/participate";
    }

    @GetMapping("/rooms/{roomCode}/participate")
    public String participantForm(@PathVariable String roomCode,
                                  HttpServletRequest request, Model model) {
        Optional<String> tokenOpt = CookieUtil.get(request, PARTICIPANT_COOKIE);
        if (tokenOpt.isEmpty()) return "redirect:/rooms/" + roomCode + "/join";

        Room room = roomService.getByCode(roomCode);
        Participant participant;
        try {
            participant = participantService.getByEditToken(tokenOpt.get());
        } catch (ParticipantNotFoundException e) {
            return "redirect:/rooms/" + roomCode + "/join";
        }

        model.addAttribute("room", room);
        model.addAttribute("participant", participant);
        model.addAttribute("areas", getUniqueAreas());
        return "participant/form";
    }

    @PostMapping("/rooms/{roomCode}/participate/step1")
    @ResponseBody
    public ResponseEntity<String> saveStep1(@PathVariable String roomCode,
                                             @RequestBody AvailabilityRequest req,
                                             HttpServletRequest request) {
        String token = CookieUtil.get(request, PARTICIPANT_COOKIE)
                .orElseThrow(() -> new ParticipantNotFoundException("No token"));
        participantService.saveAvailability(token, req);
        return ResponseEntity.ok("ok");
    }

    @PostMapping("/rooms/{roomCode}/participate/step2")
    @ResponseBody
    public ResponseEntity<String> saveStep2(@PathVariable String roomCode,
                                             @RequestBody LocationRequest req,
                                             HttpServletRequest request) {
        String token = CookieUtil.get(request, PARTICIPANT_COOKIE)
                .orElseThrow(() -> new ParticipantNotFoundException("No token"));
        participantService.saveLocation(token, req);
        return ResponseEntity.ok("ok");
    }

    @PostMapping("/rooms/{roomCode}/participate/step3")
    @ResponseBody
    public ResponseEntity<String> saveStep3(@PathVariable String roomCode,
                                             @RequestBody TravelRequest req,
                                             HttpServletRequest request) {
        String token = CookieUtil.get(request, PARTICIPANT_COOKIE)
                .orElseThrow(() -> new ParticipantNotFoundException("No token"));
        participantService.saveTravel(token, req);
        return ResponseEntity.ok("ok");
    }

    @PostMapping("/rooms/{roomCode}/participate/step4")
    @ResponseBody
    public ResponseEntity<String> saveStep4(@PathVariable String roomCode,
                                             @RequestBody PreferencesRequest req,
                                             HttpServletRequest request) {
        String token = CookieUtil.get(request, PARTICIPANT_COOKIE)
                .orElseThrow(() -> new ParticipantNotFoundException("No token"));
        participantService.savePreferences(token, req);
        try { recommendationService.triggerUpdate(roomCode); } catch (Exception ignored) {}
        return ResponseEntity.ok("ok");
    }

    @GetMapping("/api/places/search")
    @ResponseBody
    public List<Place> searchPlaces(@RequestParam String q) {
        return placeProvider.search(q);
    }

    @GetMapping("/api/places/area")
    @ResponseBody
    public List<Place> placesByArea(@RequestParam String area) {
        return placeProvider.getByArea(area);
    }

    private List<String> getUniqueAreas() {
        return placeProvider.getAll().stream()
                .map(Place::getArea)
                .filter(a -> a != null && !a.isBlank())
                .distinct().sorted().toList();
    }
}
