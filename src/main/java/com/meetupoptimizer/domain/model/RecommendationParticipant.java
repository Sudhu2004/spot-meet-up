package com.meetupoptimizer.domain.model;

public class RecommendationParticipant {
    private Long id;
    private Long recommendationId;
    private Long participantId;
    private String participantName;
    private double effectiveScore;
    private boolean canAttend;
    private int travelMinutes;

    public RecommendationParticipant() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getRecommendationId() { return recommendationId; }
    public void setRecommendationId(Long recommendationId) { this.recommendationId = recommendationId; }

    public Long getParticipantId() { return participantId; }
    public void setParticipantId(Long participantId) { this.participantId = participantId; }

    public String getParticipantName() { return participantName; }
    public void setParticipantName(String participantName) { this.participantName = participantName; }

    public double getEffectiveScore() { return effectiveScore; }
    public void setEffectiveScore(double effectiveScore) { this.effectiveScore = effectiveScore; }

    public boolean isCanAttend() { return canAttend; }
    public void setCanAttend(boolean canAttend) { this.canAttend = canAttend; }

    public int getTravelMinutes() { return travelMinutes; }
    public void setTravelMinutes(int travelMinutes) { this.travelMinutes = travelMinutes; }
}
