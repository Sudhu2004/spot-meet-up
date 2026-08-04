package com.meetupoptimizer.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "votes",
       uniqueConstraints = @UniqueConstraint(columnNames = {"recommendation_id", "participant_id"}))
public class VoteEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "recommendation_id", nullable = false)
    private Long recommendationId;

    @Column(name = "participant_id", nullable = false)
    private Long participantId;

    @Column(nullable = false)
    private int rank;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @PrePersist void onCreate() { createdAt = LocalDateTime.now(); }

    public Long getId()                          { return id; }
    public void setId(Long id)                   { this.id = id; }
    public Long getRecommendationId()            { return recommendationId; }
    public void setRecommendationId(Long r)      { this.recommendationId = r; }
    public Long getParticipantId()               { return participantId; }
    public void setParticipantId(Long p)         { this.participantId = p; }
    public int getRank()                         { return rank; }
    public void setRank(int rank)                { this.rank = rank; }
    public LocalDateTime getCreatedAt()          { return createdAt; }
    public void setCreatedAt(LocalDateTime t)    { this.createdAt = t; }
}
