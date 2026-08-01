package com.meetupoptimizer.provider.places;

import com.meetupoptimizer.domain.model.ActivityType;

public class Place {
    private String id;
    private String name;
    private String area;
    private ActivityType activityType;
    private Double latitude;
    private Double longitude;
    private String description;

    public Place() {}

    public Place(String id, String name, String area, ActivityType activityType,
                 Double latitude, Double longitude, String description) {
        this.id           = id;
        this.name         = name;
        this.area         = area;
        this.activityType = activityType;
        this.latitude     = latitude;
        this.longitude    = longitude;
        this.description  = description;
    }

    public String getId()              { return id; }
    public void setId(String id)       { this.id = id; }

    public String getName()            { return name; }
    public void setName(String name)   { this.name = name; }

    public String getArea()            { return area; }
    public void setArea(String area)   { this.area = area; }

    public ActivityType getActivityType()                  { return activityType; }
    public void setActivityType(ActivityType activityType) { this.activityType = activityType; }

    public Double getLatitude()              { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public Double getLongitude()               { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }

    public String getDescription()               { return description; }
    public void setDescription(String description) { this.description = description; }
}
