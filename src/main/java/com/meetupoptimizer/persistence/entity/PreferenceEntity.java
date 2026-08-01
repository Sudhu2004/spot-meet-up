package com.meetupoptimizer.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "preferences")
public class PreferenceEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "participant_id", nullable = false)
    private ParticipantEntity participant;

    @Column(nullable = false)
    private int priority;

    @Column(name = "activity_type", nullable = false, length = 20)
    private String activityType;

    @Column(name = "location_type", nullable = false, length = 10)
    private String locationType;

    @Column(name = "area_name", length = 100)
    private String areaName;

    @Column(name = "place_name", length = 200)
    private String placeName;

    @Column(name = "place_provider_id", length = 200)
    private String placeProviderId;

    @Column(name = "place_latitude")
    private Double placeLatitude;

    @Column(name = "place_longitude")
    private Double placeLongitude;

    @Column(name = "travel_override", nullable = false)
    private boolean travelOverride;

    @Column(name = "estimated_travel_minutes")
    private Integer estimatedTravelMinutes;

    public Long getId()                               { return id; }
    public void setId(Long id)                        { this.id = id; }
    public ParticipantEntity getParticipant()          { return participant; }
    public void setParticipant(ParticipantEntity p)    { this.participant = p; }
    public int getPriority()                          { return priority; }
    public void setPriority(int priority)             { this.priority = priority; }
    public String getActivityType()                   { return activityType; }
    public void setActivityType(String a)             { this.activityType = a; }
    public String getLocationType()                   { return locationType; }
    public void setLocationType(String l)             { this.locationType = l; }
    public String getAreaName()                       { return areaName; }
    public void setAreaName(String a)                 { this.areaName = a; }
    public String getPlaceName()                      { return placeName; }
    public void setPlaceName(String p)                { this.placeName = p; }
    public String getPlaceProviderId()                { return placeProviderId; }
    public void setPlaceProviderId(String p)          { this.placeProviderId = p; }
    public Double getPlaceLatitude()                  { return placeLatitude; }
    public void setPlaceLatitude(Double l)            { this.placeLatitude = l; }
    public Double getPlaceLongitude()                 { return placeLongitude; }
    public void setPlaceLongitude(Double l)           { this.placeLongitude = l; }
    public boolean isTravelOverride()                 { return travelOverride; }
    public void setTravelOverride(boolean t)          { this.travelOverride = t; }
    public Integer getEstimatedTravelMinutes()        { return estimatedTravelMinutes; }
    public void setEstimatedTravelMinutes(Integer m)  { this.estimatedTravelMinutes = m; }
}
