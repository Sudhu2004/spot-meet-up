package com.meetupoptimizer.persistence.mapper;

import com.meetupoptimizer.domain.model.ActivityType;
import com.meetupoptimizer.domain.model.Room;
import com.meetupoptimizer.domain.model.RoomStatus;
import com.meetupoptimizer.persistence.entity.RoomEntity;

import java.util.Arrays;
import java.util.List;

public class RoomMapper {

    public static Room toDomain(RoomEntity e) {
        if (e == null) return null;
        Room r = new Room();
        r.setId(e.getId());
        r.setRoomCode(e.getRoomCode());
        r.setName(e.getName());
        r.setDescription(e.getDescription());
        r.setStatus(RoomStatus.valueOf(e.getStatus()));
        r.setExpiryTime(e.getExpiryTime());
        r.setOrganizerToken(e.getOrganizerToken());
        r.setCustomActivityOptions(e.getCustomActivityOptions());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());

        if (e.getPossibleDays() != null && !e.getPossibleDays().isBlank()) {
            r.setPossibleDays(Arrays.asList(e.getPossibleDays().split(",")));
        }
        if (e.getActivityTypes() != null && !e.getActivityTypes().isBlank()) {
            List<ActivityType> types = Arrays.stream(e.getActivityTypes().split(","))
                    .map(String::trim).map(ActivityType::valueOf).toList();
            r.setAllowedActivityTypes(types);
        }
        return r;
    }

    public static RoomEntity toEntity(Room r) {
        if (r == null) return null;
        RoomEntity e = new RoomEntity();
        e.setId(r.getId());
        e.setRoomCode(r.getRoomCode());
        e.setName(r.getName());
        e.setDescription(r.getDescription());
        e.setStatus(r.getStatus().name());
        e.setExpiryTime(r.getExpiryTime());
        e.setOrganizerToken(r.getOrganizerToken());
        e.setCustomActivityOptions(r.getCustomActivityOptions());
        e.setCreatedAt(r.getCreatedAt());   // ← add this
        e.setUpdatedAt(r.getUpdatedAt());   // ← add this
        if (r.getPossibleDays() != null) e.setPossibleDays(String.join(",", r.getPossibleDays()));
        if (r.getAllowedActivityTypes() != null) {
            e.setActivityTypes(r.getAllowedActivityTypes().stream()
                    .map(ActivityType::name).reduce("", (a, b) -> a.isEmpty() ? b : a + "," + b));
        }
        return e;
    }
}
