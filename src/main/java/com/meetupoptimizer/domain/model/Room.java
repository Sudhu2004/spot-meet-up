package com.meetupoptimizer.domain.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Room {
    private Long id;
    private String roomCode;
    private String name;
    private String description;
    private RoomStatus status;
    private LocalDateTime expiryTime;
    private String organizerToken;
    private List<String> possibleDays;
    private List<ActivityType> allowedActivityTypes;
    private String customActivityOptions;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<Participant> participants = new ArrayList<>();

    public Room() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRoomCode() { return roomCode; }
    public void setRoomCode(String roomCode) { this.roomCode = roomCode; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public RoomStatus getStatus() { return status; }
    public void setStatus(RoomStatus status) { this.status = status; }
    public LocalDateTime getExpiryTime() { return expiryTime; }
    public void setExpiryTime(LocalDateTime expiryTime) { this.expiryTime = expiryTime; }
    public String getOrganizerToken() { return organizerToken; }
    public void setOrganizerToken(String organizerToken) { this.organizerToken = organizerToken; }
    public List<String> getPossibleDays() { return possibleDays; }
    public void setPossibleDays(List<String> possibleDays) { this.possibleDays = possibleDays; }
    public List<ActivityType> getAllowedActivityTypes() { return allowedActivityTypes; }
    public void setAllowedActivityTypes(List<ActivityType> allowedActivityTypes) { this.allowedActivityTypes = allowedActivityTypes; }
    public String getCustomActivityOptions() { return customActivityOptions; }
    public void setCustomActivityOptions(String customActivityOptions) { this.customActivityOptions = customActivityOptions; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public List<Participant> getParticipants() { return participants; }
    public void setParticipants(List<Participant> participants) { this.participants = participants; }
    public boolean isOrganizer(String token) { return organizerToken != null && organizerToken.equals(token); }
    public boolean isExpired() { return expiryTime != null && LocalDateTime.now().isAfter(expiryTime); }
    public boolean isCollecting() { return status == RoomStatus.COLLECTING; }
    public boolean isVoting()     { return status == RoomStatus.VOTING; }
    public boolean isArchived()   { return status == RoomStatus.ARCHIVED; }
}
