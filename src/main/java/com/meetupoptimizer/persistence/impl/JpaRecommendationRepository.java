package com.meetupoptimizer.persistence.impl;

import com.meetupoptimizer.domain.model.Recommendation;
import com.meetupoptimizer.persistence.entity.RecommendationEntity;
import com.meetupoptimizer.persistence.jpa.SpringParticipantRepo;
import com.meetupoptimizer.persistence.jpa.SpringRecommendationRepo;
import com.meetupoptimizer.persistence.mapper.RecommendationMapper;
import com.meetupoptimizer.repository.RecommendationRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class JpaRecommendationRepository implements RecommendationRepository {

    private final SpringRecommendationRepo jpa;
    private final SpringParticipantRepo    participantRepo;

    public JpaRecommendationRepository(SpringRecommendationRepo jpa,
                                        SpringParticipantRepo participantRepo) {
        this.jpa             = jpa;
        this.participantRepo = participantRepo;
    }

    @Override
    @Transactional
    public Recommendation save(Recommendation recommendation) {
        RecommendationEntity entity = RecommendationMapper.toEntity(recommendation);
        return RecommendationMapper.toDomain(jpa.save(entity), buildNameMap(recommendation.getRoomId()));
    }

    @Override
    @Transactional
    public List<Recommendation> saveAll(List<Recommendation> recommendations) {
        if (recommendations.isEmpty()) return List.of();
        Long roomId = recommendations.get(0).getRoomId();
        Map<Long, String> names = buildNameMap(roomId);
        List<RecommendationEntity> entities = recommendations.stream()
                .map(RecommendationMapper::toEntity).toList();
        return jpa.saveAll(entities).stream()
                .map(e -> RecommendationMapper.toDomain(e, names)).toList();
    }

    @Override
    public List<Recommendation> findByRoomId(Long roomId) {
        Map<Long, String> names = buildNameMap(roomId);
        return jpa.findByRoomIdOrderByScoreDesc(roomId).stream()
                .map(e -> RecommendationMapper.toDomain(e, names)).toList();
    }

    @Override
    public Optional<Recommendation> findById(Long id) {
        return jpa.findById(id).map(e -> {
            Map<Long, String> names = buildNameMap(e.getRoomId());
            return RecommendationMapper.toDomain(e, names);
        });
    }

    @Override
    @Transactional
    public void deleteByRoomId(Long roomId) {
        jpa.deleteByRoomId(roomId);
    }

    private Map<Long, String> buildNameMap(Long roomId) {
        return participantRepo.findByRoomId(roomId).stream()
                .collect(Collectors.toMap(
                        p -> p.getId(),
                        p -> p.getName(),
                        (a, b) -> a
                ));
    }
}
