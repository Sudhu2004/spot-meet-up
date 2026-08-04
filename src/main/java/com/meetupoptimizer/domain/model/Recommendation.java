package com.meetupoptimizer.domain.model;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Recommendation {
    private Long id;
    private Long roomId;
    private String dayOfWeek;
    private LocalTime meetingTime;
    private ActivityType activityType;
    private String areaName;
    private String placeName;
    private Double placeLatitude;
    private Double placeLongitude;
    private int attendance;
    private double averageTravel;
    private double score;
    private double confidence;
    private String reason;
    private List<RecommendationParticipant> participantDetails = new ArrayList<>();

    public Recommendation() {}

    public String displayTime() {
        if (meetingTime == null) return "";
        int h = meetingTime.getHour();
        String ampm = h >= 12 ? "PM" : "AM";
        int h12 = h > 12 ? h - 12 : (h == 0 ? 12 : h);
        return String.format("%d:00 %s", h12, ampm);
    }

    public String locationLabel() {
        if (placeName != null && !placeName.isBlank()) return placeName;
        if (areaName  != null && !areaName.isBlank())  return areaName;
        return "TBD";
    }

    public long attendingCount() {
        return participantDetails.stream().filter(RecommendationParticipant::isCanAttend).count();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getRoomId() { return roomId; }
    public void setRoomId(Long roomId) { this.roomId = roomId; }

    public String getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(String dayOfWeek) { this.dayOfWeek = dayOfWeek; }

    public LocalTime getMeetingTime() { return meetingTime; }
    public void setMeetingTime(LocalTime meetingTime) { this.meetingTime = meetingTime; }

    public ActivityType getActivityType() { return activityType; }
    public void setActivityType(ActivityType activityType) { this.activityType = activityType; }

    public String getAreaName() { return areaName; }
    public void setAreaName(String areaName) { this.areaName = areaName; }

    public String getPlaceName() { return placeName; }
    public void setPlaceName(String placeName) { this.placeName = placeName; }

    public Double getPlaceLatitude() { return placeLatitude; }
    public void setPlaceLatitude(Double placeLatitude) { this.placeLatitude = placeLatitude; }

    public Double getPlaceLongitude() { return placeLongitude; }
    public void setPlaceLongitude(Double placeLongitude) { this.placeLongitude = placeLongitude; }

    public int getAttendance() { return attendance; }
    public void setAttendance(int attendance) { this.attendance = attendance; }

    public double getAverageTravel() { return averageTravel; }
    public void setAverageTravel(double averageTravel) { this.averageTravel = averageTravel; }

    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }

    public double getConfidence() { return confidence; }
    public void setConfidence(double confidence) { this.confidence = confidence; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public List<RecommendationParticipant> getParticipantDetails() { return participantDetails; }
    public void setParticipantDetails(List<RecommendationParticipant> participantDetails) { this.participantDetails = participantDetails; }
}
