package com.meetupoptimizer.repository;

import com.meetupoptimizer.domain.model.Participant;

import java.util.List;
import java.util.Optional;

public interface ParticipantRepository {
    Participant save(Participant participant);
    Optional<Participant> findById(Long id);
    Optional<Participant> findByEditToken(String token);
    List<Participant> findByRoomId(Long roomId);
    void deleteById(Long id);
}
