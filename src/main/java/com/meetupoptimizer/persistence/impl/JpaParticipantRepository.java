package com.meetupoptimizer.persistence.impl;

import com.meetupoptimizer.domain.model.*;
import com.meetupoptimizer.persistence.entity.*;
import com.meetupoptimizer.persistence.jpa.SpringParticipantRepo;
import com.meetupoptimizer.persistence.jpa.SpringRoomRepo;
import com.meetupoptimizer.persistence.mapper.ParticipantMapper;
import com.meetupoptimizer.repository.ParticipantRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaParticipantRepository implements ParticipantRepository {

    private final SpringParticipantRepo jpa;
    private final SpringRoomRepo        roomRepo;

    public JpaParticipantRepository(SpringParticipantRepo jpa, SpringRoomRepo roomRepo) {
        this.jpa      = jpa;
        this.roomRepo = roomRepo;
    }

    @Override
    @Transactional
    public Participant save(Participant participant) {
        RoomEntity room = roomRepo.findById(participant.getRoomId())
                .orElseThrow(() -> new IllegalArgumentException("Room not found: " + participant.getRoomId()));

        ParticipantEntity entity;
        if (participant.getId() != null) {
            entity = jpa.findById(participant.getId())
                    .orElse(ParticipantMapper.toEntity(participant, room));
        } else {
            entity = ParticipantMapper.toEntity(participant, room);
        }

        entity.setName(participant.getName());
        entity.setStartLocation(participant.getStartLocation());
        entity.setLatitude(participant.getLatitude());
        entity.setLongitude(participant.getLongitude());
        entity.setTravelMode(participant.getTravelMode() != null ? participant.getTravelMode().name() : null);
        entity.setComfortableTravelMinutes(participant.getComfortableTravelMinutes());
        entity.setEditToken(participant.getEditToken());
        entity.setStepCompleted(participant.getStepCompleted());
        entity.setRoom(room);

        // Sync availability slots
        entity.getAvailabilitySlots().clear();
        if (participant.getAvailabilitySlots() != null) {
            for (AvailabilitySlot slot : participant.getAvailabilitySlots()) {
                AvailabilitySlotEntity se = new AvailabilitySlotEntity();
                se.setParticipant(entity);
                se.setDayOfWeek(slot.getDayOfWeek());
                se.setAvailableFrom(slot.getAvailableFrom());
                se.setAvailableUntil(slot.getAvailableUntil());
                entity.getAvailabilitySlots().add(se);
            }
        }

        // Sync preferences
        entity.getPreferences().clear();
        if (participant.getPreferences() != null) {
            for (Preference pref : participant.getPreferences()) {
                PreferenceEntity pe = new PreferenceEntity();
                pe.setParticipant(entity);
                pe.setPriority(pref.getPriority());
                pe.setActivityType(pref.getActivityType().name());
                pe.setLocationType(pref.getLocationType().name());
                pe.setAreaName(pref.getAreaName());
                pe.setPlaceName(pref.getPlaceName());
                pe.setPlaceProviderId(pref.getPlaceProviderId());
                pe.setPlaceLatitude(pref.getPlaceLatitude());
                pe.setPlaceLongitude(pref.getPlaceLongitude());
                pe.setTravelOverride(pref.isTravelOverride());
                pe.setEstimatedTravelMinutes(pref.getEstimatedTravelMinutes());
                entity.getPreferences().add(pe);
            }
        }

        ParticipantEntity saved = jpa.save(entity);
        return ParticipantMapper.toDomain(saved);
    }

    @Override
    public Optional<Participant> findById(Long id) {
        return jpa.findById(id).map(ParticipantMapper::toDomain);
    }

    @Override
    public Optional<Participant> findByEditToken(String token) {
        return jpa.findByEditToken(token).map(ParticipantMapper::toDomain);
    }

    @Override
    public List<Participant> findByRoomId(Long roomId) {
        return jpa.findByRoomId(roomId).stream().map(ParticipantMapper::toDomain).toList();
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        jpa.deleteById(id);
    }
}
