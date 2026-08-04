package com.meetupoptimizer.persistence.jpa;

import com.meetupoptimizer.persistence.entity.RoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface SpringRoomRepo extends JpaRepository<RoomEntity, Long> {
    Optional<RoomEntity> findByRoomCode(String roomCode);
    Optional<RoomEntity> findByOrganizerToken(String organizerToken);

    @Query("SELECT r FROM RoomEntity r WHERE r.expiryTime < :before AND r.status <> 'ARCHIVED'")
    List<RoomEntity> findExpiredRooms(@Param("before") LocalDateTime before);
}
