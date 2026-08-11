package com.meetupoptimizer.persistence.impl;

import com.meetupoptimizer.domain.model.Room;
import com.meetupoptimizer.exception.RoomNotFoundException;
import com.meetupoptimizer.persistence.entity.RoomEntity;
import com.meetupoptimizer.persistence.jpa.SpringRoomRepo;
import com.meetupoptimizer.persistence.mapper.RoomMapper;
import com.meetupoptimizer.repository.RoomRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class JpaRoomRepository implements RoomRepository {

    private final SpringRoomRepo jpa;

    public JpaRoomRepository(SpringRoomRepo jpa) {
        this.jpa = jpa;
    }

    @Override
    @Transactional
    public Room save(Room room) {
        RoomEntity entity;
        if (room.getId() != null) {
            // Load the existing entity so JPA orphan-removal does not delete participants
            entity = jpa.findById(room.getId()).orElse(new RoomEntity());
        } else {
            entity = new RoomEntity();
        }
        entity.setRoomCode(room.getRoomCode());
        entity.setName(room.getName());
        entity.setDescription(room.getDescription());
        entity.setStatus(room.getStatus().name());
        entity.setExpiryTime(room.getExpiryTime());
        entity.setOrganizerToken(room.getOrganizerToken());
        entity.setCustomActivityOptions(room.getCustomActivityOptions());
        entity.setCreatedAt(room.getCreatedAt());
        entity.setUpdatedAt(room.getUpdatedAt());
        if (room.getPossibleDays() != null)
            entity.setPossibleDays(String.join(",", room.getPossibleDays()));
        if (room.getAllowedActivityTypes() != null)
            entity.setActivityTypes(room.getAllowedActivityTypes().stream()
                    .map(at -> at.name())
                    .reduce("", (a, b) -> a.isEmpty() ? b : a + "," + b));
        return RoomMapper.toDomain(jpa.save(entity));
    }

    @Override
    public Optional<Room> findById(Long id) {
        return jpa.findById(id).map(RoomMapper::toDomain);
    }

    @Override
    public Optional<Room> findByRoomCode(String roomCode) {
        return jpa.findByRoomCode(roomCode).map(RoomMapper::toDomain);
    }

    @Override
    public Optional<Room> findByOrganizerToken(String token) {
        return jpa.findByOrganizerToken(token).map(RoomMapper::toDomain);
    }

    @Override
    public List<Room> findExpiredRooms(LocalDateTime before) {
        return jpa.findExpiredRooms(before).stream().map(RoomMapper::toDomain).toList();
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        jpa.deleteById(id);
    }
}
