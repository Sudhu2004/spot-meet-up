package com.meetupoptimizer.dto;

import java.util.List;

public class VoteRequest {
    private List<Long> rankedRecommendationIds;

    public List<Long> getRankedRecommendationIds()          { return rankedRecommendationIds; }
    public void setRankedRecommendationIds(List<Long> ids)  { this.rankedRecommendationIds = ids; }
}
