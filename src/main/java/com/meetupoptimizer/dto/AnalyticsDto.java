package com.meetupoptimizer.dto;

import java.util.LinkedHashMap;
import java.util.Map;

public class AnalyticsDto {

    private Map<String, Integer> activityDistribution = new LinkedHashMap<>();
    private Map<String, Integer> areaPopularity       = new LinkedHashMap<>();
    private Map<String, Map<String, Integer>> availabilityHeatmap = new LinkedHashMap<>();
    private int totalParticipants;
    private int completedParticipants;

    public Map<String, Integer> getActivityDistribution()                    { return activityDistribution; }
    public void setActivityDistribution(Map<String, Integer> m)              { this.activityDistribution = m; }
    public Map<String, Integer> getAreaPopularity()                          { return areaPopularity; }
    public void setAreaPopularity(Map<String, Integer> m)                    { this.areaPopularity = m; }
    public Map<String, Map<String, Integer>> getAvailabilityHeatmap()        { return availabilityHeatmap; }
    public void setAvailabilityHeatmap(Map<String, Map<String, Integer>> m)  { this.availabilityHeatmap = m; }
    public int getTotalParticipants()                                        { return totalParticipants; }
    public void setTotalParticipants(int n)                                  { this.totalParticipants = n; }
    public int getCompletedParticipants()                                    { return completedParticipants; }
    public void setCompletedParticipants(int n)                              { this.completedParticipants = n; }
}
