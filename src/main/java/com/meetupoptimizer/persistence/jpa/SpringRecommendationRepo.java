package com.meetupoptimizer.persistence.jpa;

import com.meetupoptimizer.persistence.entity.RecommendationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpringRecommendationRepo extends JpaRepository<RecommendationEntity, Long> {
    List<RecommendationEntity> findByRoomIdOrderByScoreDesc(Long roomId);

    @org.springframework.data.jpa.repository.Modifying
    @org.springframework.transaction.annotation.Transactional
    void deleteByRoomId(Long roomId);
}
