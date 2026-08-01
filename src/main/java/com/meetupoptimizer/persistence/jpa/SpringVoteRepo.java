package com.meetupoptimizer.persistence.jpa;

import com.meetupoptimizer.persistence.entity.VoteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SpringVoteRepo extends JpaRepository<VoteEntity, Long> {
    List<VoteEntity> findByRecommendationId(Long recommendationId);
    List<VoteEntity> findByParticipantId(Long participantId);
    Optional<VoteEntity> findByRecommendationIdAndParticipantId(Long recommendationId, Long participantId);

    @Query("SELECT v FROM VoteEntity v WHERE v.recommendationId IN " +
           "(SELECT r.id FROM RecommendationEntity r WHERE r.roomId = :roomId)")
    List<VoteEntity> findByRoomId(@Param("roomId") Long roomId);

    @Query("DELETE FROM VoteEntity v WHERE v.participantId = :participantId AND v.recommendationId IN " +
           "(SELECT r.id FROM RecommendationEntity r WHERE r.roomId = :roomId)")
    @org.springframework.data.jpa.repository.Modifying
    @org.springframework.transaction.annotation.Transactional
    void deleteByParticipantIdAndRoomId(@Param("participantId") Long participantId,
                                        @Param("roomId") Long roomId);
}
