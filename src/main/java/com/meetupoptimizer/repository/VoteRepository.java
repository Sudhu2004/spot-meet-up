package com.meetupoptimizer.repository;

import com.meetupoptimizer.domain.model.Vote;

import java.util.List;
import java.util.Optional;

public interface VoteRepository {
    Vote save(Vote vote);
    List<Vote> findByRecommendationId(Long recommendationId);
    List<Vote> findByParticipantId(Long participantId);
    Optional<Vote> findByRecommendationIdAndParticipantId(Long recommendationId, Long participantId);
    List<Vote> findByRoomId(Long roomId);
    void deleteByParticipantIdAndRoomId(Long participantId, Long roomId);
}
