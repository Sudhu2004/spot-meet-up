package com.meetupoptimizer.persistence.impl;

import com.meetupoptimizer.domain.model.Vote;
import com.meetupoptimizer.persistence.entity.VoteEntity;
import com.meetupoptimizer.persistence.jpa.SpringVoteRepo;
import com.meetupoptimizer.repository.VoteRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaVoteRepository implements VoteRepository {

    private final SpringVoteRepo jpa;

    public JpaVoteRepository(SpringVoteRepo jpa) { this.jpa = jpa; }

    @Override
    @Transactional
    public Vote save(Vote vote) {
        VoteEntity e = toEntity(vote);
        return toDomain(jpa.save(e));
    }

    @Override
    public List<Vote> findByRecommendationId(Long recommendationId) {
        return jpa.findByRecommendationId(recommendationId).stream().map(this::toDomain).toList();
    }

    @Override
    public List<Vote> findByParticipantId(Long participantId) {
        return jpa.findByParticipantId(participantId).stream().map(this::toDomain).toList();
    }

    @Override
    public Optional<Vote> findByRecommendationIdAndParticipantId(Long recId, Long partId) {
        return jpa.findByRecommendationIdAndParticipantId(recId, partId).map(this::toDomain);
    }

    @Override
    public List<Vote> findByRoomId(Long roomId) {
        return jpa.findByRoomId(roomId).stream().map(this::toDomain).toList();
    }

    @Override
    @Transactional
    public void deleteByParticipantIdAndRoomId(Long participantId, Long roomId) {
        jpa.deleteByParticipantIdAndRoomId(participantId, roomId);
    }

    private Vote toDomain(VoteEntity e) {
        Vote v = new Vote();
        v.setId(e.getId());
        v.setRecommendationId(e.getRecommendationId());
        v.setParticipantId(e.getParticipantId());
        v.setRank(e.getRank());
        v.setCreatedAt(e.getCreatedAt());
        return v;
    }

    private VoteEntity toEntity(Vote v) {
        VoteEntity e = new VoteEntity();
        e.setId(v.getId());
        e.setRecommendationId(v.getRecommendationId());
        e.setParticipantId(v.getParticipantId());
        e.setRank(v.getRank());
        return e;
    }
}
