package com.meetupoptimizer.domain.model;

public class Preference {
    private Long id;
    private Long participantId;
    private int priority;
    private ActivityType activityType;
    private LocationType locationType;
    private String areaName;
    private String placeName;
    private String placeProviderId;
    private Double placeLatitude;
    private Double placeLongitude;
    private boolean travelOverride;
    private Integer estimatedTravelMinutes;

    public Preference() {}

    public int priorityWeight() {
        return switch (priority) {
            case 1 -> 100;
            case 2 -> 60;
            case 3 -> 30;
            default -> 10;
        };
    }

    public String locationLabel() {
        if (locationType == LocationType.PLACE && placeName != null) return placeName;
        if (locationType == LocationType.AREA  && areaName  != null) return areaName;
        return "Any";
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getParticipantId() { return participantId; }
    public void setParticipantId(Long participantId) { this.participantId = participantId; }

    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }

    public ActivityType getActivityType() { return activityType; }
    public void setActivityType(ActivityType activityType) { this.activityType = activityType; }

    public LocationType getLocationType() { return locationType; }
    public void setLocationType(LocationType locationType) { this.locationType = locationType; }

    public String getAreaName() { return areaName; }
    public void setAreaName(String areaName) { this.areaName = areaName; }

    public String getPlaceName() { return placeName; }
    public void setPlaceName(String placeName) { this.placeName = placeName; }

    public String getPlaceProviderId() { return placeProviderId; }
    public void setPlaceProviderId(String placeProviderId) { this.placeProviderId = placeProviderId; }

    public Double getPlaceLatitude() { return placeLatitude; }
    public void setPlaceLatitude(Double placeLatitude) { this.placeLatitude = placeLatitude; }

    public Double getPlaceLongitude() { return placeLongitude; }
    public void setPlaceLongitude(Double placeLongitude) { this.placeLongitude = placeLongitude; }

    public boolean isTravelOverride() { return travelOverride; }
    public void setTravelOverride(boolean travelOverride) { this.travelOverride = travelOverride; }

    public Integer getEstimatedTravelMinutes() { return estimatedTravelMinutes; }
    public void setEstimatedTravelMinutes(Integer estimatedTravelMinutes) { this.estimatedTravelMinutes = estimatedTravelMinutes; }
}
