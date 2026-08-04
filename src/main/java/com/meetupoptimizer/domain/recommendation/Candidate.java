package com.meetupoptimizer.domain.recommendation;

import com.meetupoptimizer.domain.model.ActivityType;
import com.meetupoptimizer.domain.model.LocationType;

import java.time.LocalTime;
import java.util.Objects;

public class Candidate {
    private final String dayOfWeek;
    private final LocalTime time;
    private final ActivityType activityType;
    private final LocationType locationType;
    private final String areaName;
    private final String placeName;
    private final Double latitude;
    private final Double longitude;

    public Candidate(String dayOfWeek, LocalTime time, ActivityType activityType,
                     LocationType locationType, String areaName, String placeName,
                     Double latitude, Double longitude) {
        this.dayOfWeek    = dayOfWeek;
        this.time         = time;
        this.activityType = activityType;
        this.locationType = locationType;
        this.areaName     = areaName;
        this.placeName    = placeName;
        this.latitude     = latitude;
        this.longitude    = longitude;
    }

    public String getDayOfWeek()    { return dayOfWeek; }
    public LocalTime getTime()      { return time; }
    public ActivityType getActivityType() { return activityType; }
    public LocationType getLocationType() { return locationType; }
    public String getAreaName()     { return areaName; }
    public String getPlaceName()    { return placeName; }
    public Double getLatitude()     { return latitude; }
    public Double getLongitude()    { return longitude; }

    public String locationKey() {
        if (placeName != null && !placeName.isBlank()) return placeName.toLowerCase();
        if (areaName  != null && !areaName.isBlank())  return areaName.toLowerCase();
        return "unknown";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Candidate c)) return false;
        return Objects.equals(dayOfWeek, c.dayOfWeek)
                && Objects.equals(time, c.time)
                && activityType == c.activityType
                && Objects.equals(locationKey(), c.locationKey());
    }

    @Override
    public int hashCode() {
        return Objects.hash(dayOfWeek, time, activityType, locationKey());
    }
}
