package com.meetupoptimizer.domain.model;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Participant {
    private Long id;
    private Long roomId;
    private String name;
    private String startLocation;
    private Double latitude;
    private Double longitude;
    private TravelMode travelMode;
    private Integer comfortableTravelMinutes;
    private String editToken;
    private int stepCompleted;
    private boolean left;
    private String leaveMessage;
    private LocalDateTime leftAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<AvailabilitySlot> availabilitySlots = new ArrayList<>();
    private List<Preference> preferences = new ArrayList<>();

    public Participant() {}

    public boolean isAvailableOn(String day, LocalTime time) {
        return availabilitySlots.stream().anyMatch(s -> s.covers(day, time));
    }

    public boolean hasCompletedAllSteps() { return stepCompleted >= 4; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getRoomId() { return roomId; }
    public void setRoomId(Long roomId) { this.roomId = roomId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getStartLocation() { return startLocation; }
    public void setStartLocation(String startLocation) { this.startLocation = startLocation; }
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    public TravelMode getTravelMode() { return travelMode; }
    public void setTravelMode(TravelMode travelMode) { this.travelMode = travelMode; }
    public Integer getComfortableTravelMinutes() { return comfortableTravelMinutes; }
    public void setComfortableTravelMinutes(Integer comfortableTravelMinutes) { this.comfortableTravelMinutes = comfortableTravelMinutes; }
    public String getEditToken() { return editToken; }
    public void setEditToken(String editToken) { this.editToken = editToken; }
    public int getStepCompleted() { return stepCompleted; }
    public void setStepCompleted(int stepCompleted) { this.stepCompleted = stepCompleted; }
    public boolean isLeft() { return left; }
    public void setLeft(boolean left) { this.left = left; }
    public String getLeaveMessage() { return leaveMessage; }
    public void setLeaveMessage(String leaveMessage) { this.leaveMessage = leaveMessage; }
    public LocalDateTime getLeftAt() { return leftAt; }
    public void setLeftAt(LocalDateTime leftAt) { this.leftAt = leftAt; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public List<AvailabilitySlot> getAvailabilitySlots() { return availabilitySlots; }
    public void setAvailabilitySlots(List<AvailabilitySlot> availabilitySlots) { this.availabilitySlots = availabilitySlots; }
    public List<Preference> getPreferences() { return preferences; }
    public void setPreferences(List<Preference> preferences) { this.preferences = preferences; }
}
