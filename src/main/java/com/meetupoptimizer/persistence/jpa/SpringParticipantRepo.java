package com.meetupoptimizer.persistence.jpa;

import com.meetupoptimizer.persistence.entity.ParticipantEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SpringParticipantRepo extends JpaRepository<ParticipantEntity, Long> {
    Optional<ParticipantEntity> findByEditToken(String editToken);

    @org.springframework.data.jpa.repository.Query("SELECT p FROM ParticipantEntity p WHERE p.room.id = :roomId")
    List<ParticipantEntity> findByRoomId(@org.springframework.data.repository.query.Param("roomId") Long roomId);
}
