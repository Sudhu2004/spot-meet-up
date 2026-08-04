package com.meetupoptimizer.service;

import com.meetupoptimizer.domain.model.*;
import com.meetupoptimizer.dto.*;
import com.meetupoptimizer.exception.ParticipantNotFoundException;
import com.meetupoptimizer.exception.RoomNotFoundException;
import com.meetupoptimizer.repository.ParticipantRepository;
import com.meetupoptimizer.repository.RoomRepository;
import com.meetupoptimizer.util.TokenGenerator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ParticipantService {

    private final ParticipantRepository participantRepository;
    private final RoomRepository        roomRepository;

    public ParticipantService(ParticipantRepository participantRepository,
                               RoomRepository roomRepository) {
        this.participantRepository = participantRepository;
        this.roomRepository        = roomRepository;
    }

    @Transactional
    public Participant joinRoom(String roomCode, String participantName) {
        Room room = roomRepository.findByRoomCode(roomCode)
                .orElseThrow(() -> new RoomNotFoundException(roomCode));

        Participant p = new Participant();
        p.setRoomId(room.getId());
        p.setName(participantName.trim());
        p.setEditToken(TokenGenerator.generateToken());
        p.setStepCompleted(0);
        p.setCreatedAt(LocalDateTime.now());
        p.setUpdatedAt(LocalDateTime.now());
        return participantRepository.save(p);
    }

    public Participant getByEditToken(String token) {
        return participantRepository.findByEditToken(token)
                .orElseThrow(() -> new ParticipantNotFoundException("No participant for token"));
    }

    public Participant getById(Long id) {
        return participantRepository.findById(id)
                .orElseThrow(() -> new ParticipantNotFoundException("Participant not found: " + id));
    }

    public List<Participant> getByRoomId(Long roomId) {
        return participantRepository.findByRoomId(roomId);
    }

    @Transactional
    public Participant saveAvailability(String editToken, AvailabilityRequest request) {
        Participant p = getByEditToken(editToken);
        List<AvailabilitySlot> slots = new ArrayList<>();
        if (request.getSlots() != null) {
            for (AvailabilityRequest.SlotDto dto : request.getSlots()) {
                AvailabilitySlot slot = new AvailabilitySlot();
                slot.setDayOfWeek(dto.getDayOfWeek().toUpperCase());
                slot.setAvailableFrom(LocalTime.parse(dto.getAvailableFrom()));
                slot.setAvailableUntil(LocalTime.parse(dto.getAvailableUntil()));
                slots.add(slot);
            }
        }
        p.setAvailabilitySlots(slots);
        if (p.getStepCompleted() < 1) p.setStepCompleted(1);
        p.setUpdatedAt(LocalDateTime.now());
        return participantRepository.save(p);
    }

    @Transactional
    public Participant saveLocation(String editToken, LocationRequest request) {
        Participant p = getByEditToken(editToken);
        p.setStartLocation(request.getStartLocation());
        p.setLatitude(request.getLatitude());
        p.setLongitude(request.getLongitude());
        if (p.getStepCompleted() < 2) p.setStepCompleted(2);
        p.setUpdatedAt(LocalDateTime.now());
        return participantRepository.save(p);
    }

    @Transactional
    public Participant saveTravel(String editToken, TravelRequest request) {
        Participant p = getByEditToken(editToken);
        p.setTravelMode(TravelMode.valueOf(request.getTravelMode().toUpperCase()));
        p.setComfortableTravelMinutes(request.getComfortableTravelMinutes());
        if (p.getStepCompleted() < 3) p.setStepCompleted(3);
        p.setUpdatedAt(LocalDateTime.now());
        return participantRepository.save(p);
    }

    @Transactional
    public Participant savePreferences(String editToken, PreferencesRequest request) {
        Participant p = getByEditToken(editToken);
        List<Preference> prefs = new ArrayList<>();
        if (request.getPreferences() != null) {
            int rank = 1;
            for (PreferencesRequest.PreferenceDto dto : request.getPreferences()) {
                Preference pref = new Preference();
                pref.setParticipantId(p.getId());
                pref.setPriority(rank++);
                pref.setActivityType(ActivityType.valueOf(dto.getActivityType().toUpperCase()));
                pref.setLocationType(LocationType.valueOf(dto.getLocationType().toUpperCase()));
                pref.setAreaName(dto.getAreaName());
                pref.setPlaceName(dto.getPlaceName());
                pref.setPlaceProviderId(dto.getPlaceProviderId());
                pref.setPlaceLatitude(dto.getPlaceLatitude());
                pref.setPlaceLongitude(dto.getPlaceLongitude());
                prefs.add(pref);
            }
        }
        p.setPreferences(prefs);
        if (p.getStepCompleted() < 4) p.setStepCompleted(4);
        p.setUpdatedAt(LocalDateTime.now());
        return participantRepository.save(p);
    }
}
