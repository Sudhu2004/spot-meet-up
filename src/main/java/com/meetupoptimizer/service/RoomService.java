package com.meetupoptimizer.service;

import com.meetupoptimizer.domain.model.ActivityType;
import com.meetupoptimizer.domain.model.Room;
import com.meetupoptimizer.domain.model.RoomStatus;
import com.meetupoptimizer.dto.CreateRoomRequest;
import com.meetupoptimizer.exception.RoomNotFoundException;
import com.meetupoptimizer.exception.UnauthorizedException;
import com.meetupoptimizer.repository.RoomRepository;
import com.meetupoptimizer.util.TokenGenerator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) { this.roomRepository = roomRepository; }

    @Transactional
    public Room createRoom(CreateRoomRequest request) {
        Room room = new Room();
        room.setRoomCode(generateUniqueCode());
        room.setName(request.getName());
        room.setDescription(request.getDescription());
        room.setStatus(RoomStatus.COLLECTING);
        room.setExpiryTime(LocalDateTime.now().plusDays(Math.max(1, request.getExpiryDays())));
        room.setOrganizerToken(TokenGenerator.generateToken());
        room.setPossibleDays(request.getPossibleDays());
        room.setCustomActivityOptions(request.getCustomActivityOptions());
        room.setAllowedActivityTypes(
                request.getActivityTypes().stream()
                        .map(String::toUpperCase)
                        .map(ActivityType::valueOf)
                        .toList()
        );
        room.setCreatedAt(LocalDateTime.now());
        room.setUpdatedAt(LocalDateTime.now());
        return roomRepository.save(room);
    }

    public Room getByCode(String roomCode) {
        return roomRepository.findByRoomCode(roomCode)
                .orElseThrow(() -> new RoomNotFoundException(roomCode));
    }

    public Room getById(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new RoomNotFoundException("id=" + id));
    }

    @Transactional
    public Room finalizeRoom(String roomCode, String organizerToken) {
        Room room = getByCode(roomCode);
        if (!room.isOrganizer(organizerToken)) throw new UnauthorizedException("Invalid organizer token");
        if (!room.isCollecting()) throw new IllegalStateException("Room is not in collecting state");
        room.setStatus(RoomStatus.VOTING);
        room.setUpdatedAt(LocalDateTime.now());
        return roomRepository.save(room);
    }

    @Transactional
    public void archiveRoom(Long roomId) {
        roomRepository.findById(roomId).ifPresent(room -> {
            room.setStatus(RoomStatus.ARCHIVED);
            room.setUpdatedAt(LocalDateTime.now());
            roomRepository.save(room);
        });
    }

    public List<Room> findExpiredRooms(LocalDateTime before) {
        return roomRepository.findExpiredRooms(before);
    }

    @Transactional
    public void deleteRoom(Long id) { roomRepository.deleteById(id); }

    private String generateUniqueCode() {
        String code;
        do { code = TokenGenerator.generateRoomCode(); }
        while (roomRepository.findByRoomCode(code).isPresent());
        return code;
    }
}
