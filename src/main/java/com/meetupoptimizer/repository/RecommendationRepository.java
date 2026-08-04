package com.meetupoptimizer.repository;

import com.meetupoptimizer.domain.model.Recommendation;

import java.util.List;
import java.util.Optional;

public interface RecommendationRepository {
    Recommendation save(Recommendation recommendation);
    List<Recommendation> saveAll(List<Recommendation> recommendations);
    List<Recommendation> findByRoomId(Long roomId);
    Optional<Recommendation> findById(Long id);
    void deleteByRoomId(Long roomId);
}
