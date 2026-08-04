package com.meetupoptimizer.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "recommendation_participants")
public class RecommendationParticipantEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recommendation_id", nullable = false)
    private RecommendationEntity recommendation;

    @Column(name = "participant_id", nullable = false)
    private Long participantId;

    @Column(name = "effective_score", nullable = false)
    private double effectiveScore;

    @Column(name = "can_attend", nullable = false)
    private boolean canAttend;

    @Column(name = "travel_minutes", nullable = false)
    private int travelMinutes;

    public Long getId()                                        { return id; }
    public void setId(Long id)                                 { this.id = id; }
    public RecommendationEntity getRecommendation()             { return recommendation; }
    public void setRecommendation(RecommendationEntity r)       { this.recommendation = r; }
    public Long getParticipantId()                             { return participantId; }
    public void setParticipantId(Long participantId)           { this.participantId = participantId; }
    public double getEffectiveScore()                          { return effectiveScore; }
    public void setEffectiveScore(double effectiveScore)       { this.effectiveScore = effectiveScore; }
    public boolean isCanAttend()                               { return canAttend; }
    public void setCanAttend(boolean canAttend)                { this.canAttend = canAttend; }
    public int getTravelMinutes()                              { return travelMinutes; }
    public void setTravelMinutes(int travelMinutes)            { this.travelMinutes = travelMinutes; }
}
