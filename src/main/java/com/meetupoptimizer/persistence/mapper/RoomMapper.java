package com.meetupoptimizer.persistence.mapper;

import com.meetupoptimizer.domain.model.ActivityType;
import com.meetupoptimizer.domain.model.Room;
import com.meetupoptimizer.domain.model.RoomStatus;
import com.meetupoptimizer.persistence.entity.RoomEntity;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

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
        r.setPossibleDays(parseCsv(e.getPossibleDays()));
        r.setAllowedActivityTypes(parseCsvEnum(e.getActivityTypes()));
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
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
        e.setPossibleDays(joinCsv(r.getPossibleDays()));
        e.setActivityTypes(joinEnumCsv(r.getAllowedActivityTypes()));
        e.setCreatedAt(r.getCreatedAt());
        e.setUpdatedAt(r.getUpdatedAt());
        return e;
    }

    private static List<String> parseCsv(String csv) {
        if (csv == null || csv.isBlank()) return List.of();
        return Arrays.stream(csv.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }

    private static List<ActivityType> parseCsvEnum(String csv) {
        return parseCsv(csv).stream()
                .map(String::toUpperCase)
                .map(ActivityType::valueOf)
                .collect(Collectors.toList());
    }

    private static String joinCsv(List<String> list) {
        if (list == null) return "";
        return String.join(",", list);
    }

    private static String joinEnumCsv(List<ActivityType> list) {
        if (list == null) return "";
        return list.stream().map(Enum::name).collect(Collectors.joining(","));
    }
}
