package com.meetupoptimizer.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "recommendations")
public class RecommendationEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "room_id", nullable = false)
    private Long roomId;

    @Column(name = "day_of_week", nullable = false, length = 10)
    private String dayOfWeek;

    @Column(name = "meeting_time", nullable = false)
    private LocalTime meetingTime;

    @Column(name = "activity_type", nullable = false, length = 20)
    private String activityType;

    @Column(name = "area_name", length = 100)
    private String areaName;

    @Column(name = "place_name", length = 200)
    private String placeName;

    @Column(name = "place_latitude")
    private Double placeLatitude;

    @Column(name = "place_longitude")
    private Double placeLongitude;

    @Column(nullable = false)
    private int attendance;

    @Column(name = "average_travel", nullable = false)
    private double averageTravel;

    @Column(nullable = false)
    private double score;

    @Column(nullable = false)
    private double confidence;

    @Column(columnDefinition = "TEXT")
    private String reason;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "recommendation", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RecommendationParticipantEntity> participantDetails = new ArrayList<>();

    @PrePersist void onCreate() { createdAt = LocalDateTime.now(); }

    public Long getId()                               { return id; }
    public void setId(Long id)                        { this.id = id; }
    public Long getRoomId()                           { return roomId; }
    public void setRoomId(Long roomId)                { this.roomId = roomId; }
    public String getDayOfWeek()                      { return dayOfWeek; }
    public void setDayOfWeek(String d)                { this.dayOfWeek = d; }
    public LocalTime getMeetingTime()                 { return meetingTime; }
    public void setMeetingTime(LocalTime t)           { this.meetingTime = t; }
    public String getActivityType()                   { return activityType; }
    public void setActivityType(String a)             { this.activityType = a; }
    public String getAreaName()                       { return areaName; }
    public void setAreaName(String a)                 { this.areaName = a; }
    public String getPlaceName()                      { return placeName; }
    public void setPlaceName(String p)                { this.placeName = p; }
    public Double getPlaceLatitude()                  { return placeLatitude; }
    public void setPlaceLatitude(Double l)            { this.placeLatitude = l; }
    public Double getPlaceLongitude()                 { return placeLongitude; }
    public void setPlaceLongitude(Double l)           { this.placeLongitude = l; }
    public int getAttendance()                        { return attendance; }
    public void setAttendance(int a)                  { this.attendance = a; }
    public double getAverageTravel()                  { return averageTravel; }
    public void setAverageTravel(double a)            { this.averageTravel = a; }
    public double getScore()                          { return score; }
    public void setScore(double score)                { this.score = score; }
    public double getConfidence()                     { return confidence; }
    public void setConfidence(double c)               { this.confidence = c; }
    public String getReason()                         { return reason; }
    public void setReason(String reason)              { this.reason = reason; }
    public LocalDateTime getCreatedAt()               { return createdAt; }
    public void setCreatedAt(LocalDateTime t)         { this.createdAt = t; }
    public List<RecommendationParticipantEntity> getParticipantDetails() { return participantDetails; }
    public void setParticipantDetails(List<RecommendationParticipantEntity> p) { this.participantDetails = p; }
}
