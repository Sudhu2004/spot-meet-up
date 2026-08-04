package com.meetupoptimizer.persistence.mapper;

import com.meetupoptimizer.domain.model.*;
import com.meetupoptimizer.persistence.entity.*;
import java.util.ArrayList;
import java.util.List;

public class ParticipantMapper {

    public static Participant toDomain(ParticipantEntity e) {
        if (e == null) return null;
        Participant p = new Participant();
        p.setId(e.getId());
        p.setRoomId(e.getRoom() != null ? e.getRoom().getId() : null);
        p.setName(e.getName());
        p.setStartLocation(e.getStartLocation());
        p.setLatitude(e.getLatitude());
        p.setLongitude(e.getLongitude());
        p.setTravelMode(e.getTravelMode() != null ? TravelMode.valueOf(e.getTravelMode()) : null);
        p.setComfortableTravelMinutes(e.getComfortableTravelMinutes());
        p.setEditToken(e.getEditToken());
        p.setStepCompleted(e.getStepCompleted());
        p.setLeft(e.isLeft());
        p.setLeaveMessage(e.getLeaveMessage());
        p.setLeftAt(e.getLeftAt());
        p.setCreatedAt(e.getCreatedAt());
        p.setUpdatedAt(e.getUpdatedAt());

        if (e.getAvailabilitySlots() != null) {
            List<AvailabilitySlot> slots = new ArrayList<>();
            for (AvailabilitySlotEntity se : e.getAvailabilitySlots()) {
                AvailabilitySlot s = new AvailabilitySlot();
                s.setId(se.getId());
                s.setParticipantId(e.getId());
                s.setDayOfWeek(se.getDayOfWeek());
                s.setAvailableFrom(se.getAvailableFrom());
                s.setAvailableUntil(se.getAvailableUntil());
                slots.add(s);
            }
            p.setAvailabilitySlots(slots);
        }

        if (e.getPreferences() != null) {
            List<Preference> prefs = new ArrayList<>();
            for (PreferenceEntity pe : e.getPreferences()) {
                Preference pref = new Preference();
                pref.setId(pe.getId());
                pref.setParticipantId(e.getId());
                pref.setPriority(pe.getPriority());
                pref.setActivityType(ActivityType.valueOf(pe.getActivityType()));
                pref.setLocationType(LocationType.valueOf(pe.getLocationType()));
                pref.setAreaName(pe.getAreaName());
                pref.setPlaceName(pe.getPlaceName());
                pref.setPlaceProviderId(pe.getPlaceProviderId());
                pref.setPlaceLatitude(pe.getPlaceLatitude());
                pref.setPlaceLongitude(pe.getPlaceLongitude());
                pref.setTravelOverride(pe.isTravelOverride());
                pref.setEstimatedTravelMinutes(pe.getEstimatedTravelMinutes());
                prefs.add(pref);
            }
            p.setPreferences(prefs);
        }
        return p;
    }

    public static ParticipantEntity toEntity(Participant p, RoomEntity roomEntity) {
        if (p == null) return null;
        ParticipantEntity e = new ParticipantEntity();
        e.setId(p.getId());
        e.setRoom(roomEntity);
        e.setName(p.getName());
        e.setStartLocation(p.getStartLocation());
        e.setLatitude(p.getLatitude());
        e.setLongitude(p.getLongitude());
        e.setTravelMode(p.getTravelMode() != null ? p.getTravelMode().name() : null);
        e.setComfortableTravelMinutes(p.getComfortableTravelMinutes());
        e.setEditToken(p.getEditToken());
        e.setStepCompleted(p.getStepCompleted());
        e.setLeft(p.isLeft());
        e.setLeaveMessage(p.getLeaveMessage());
        e.setLeftAt(p.getLeftAt());
        return e;
    }
}
