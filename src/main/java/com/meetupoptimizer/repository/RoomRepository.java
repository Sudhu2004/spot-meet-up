package com.meetupoptimizer.repository;

import com.meetupoptimizer.domain.model.Room;

import java.util.List;
import java.util.Optional;

public interface RoomRepository {
    Room save(Room room);
    Optional<Room> findById(Long id);
    Optional<Room> findByRoomCode(String roomCode);
    Optional<Room> findByOrganizerToken(String token);
    List<Room> findExpiredRooms(java.time.LocalDateTime before);
    void deleteById(Long id);
}
