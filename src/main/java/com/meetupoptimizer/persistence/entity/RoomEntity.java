package com.meetupoptimizer.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "rooms")
public class RoomEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "room_code", nullable = false, unique = true, length = 12)
    private String roomCode;
    @Column(nullable = false, length = 200)
    private String name;
    @Column(columnDefinition = "TEXT")
    private String description;
    @Column(nullable = false, length = 20)
    private String status;
    @Column(name = "expiry_time", nullable = false)
    private LocalDateTime expiryTime;
    @Column(name = "organizer_token", nullable = false, unique = true, length = 64)
    private String organizerToken;
    @Column(name = "possible_days", nullable = false, length = 100)
    private String possibleDays;
    @Column(name = "activity_types", nullable = false, length = 200)
    private String activityTypes;
    @Column(name = "custom_activity_options", columnDefinition = "TEXT")
    private String customActivityOptions;
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<ParticipantEntity> participants = new ArrayList<>();

    @PrePersist void onCreate() { createdAt = updatedAt = LocalDateTime.now(); }
    @PreUpdate  void onUpdate() { updatedAt = LocalDateTime.now(); }

    public Long getId()                              { return id; }
    public void setId(Long id)                       { this.id = id; }
    public String getRoomCode()                      { return roomCode; }
    public void setRoomCode(String roomCode)         { this.roomCode = roomCode; }
    public String getName()                          { return name; }
    public void setName(String name)                 { this.name = name; }
    public String getDescription()                   { return description; }
    public void setDescription(String description)   { this.description = description; }
    public String getStatus()                        { return status; }
    public void setStatus(String status)             { this.status = status; }
    public LocalDateTime getExpiryTime()             { return expiryTime; }
    public void setExpiryTime(LocalDateTime t)       { this.expiryTime = t; }
    public String getOrganizerToken()                { return organizerToken; }
    public void setOrganizerToken(String t)          { this.organizerToken = t; }
    public String getPossibleDays()                  { return possibleDays; }
    public void setPossibleDays(String d)            { this.possibleDays = d; }
    public String getActivityTypes()                 { return activityTypes; }
    public void setActivityTypes(String a)           { this.activityTypes = a; }
    public String getCustomActivityOptions()         { return customActivityOptions; }
    public void setCustomActivityOptions(String s)   { this.customActivityOptions = s; }
    public LocalDateTime getCreatedAt()              { return createdAt; }
    public void setCreatedAt(LocalDateTime t)        { this.createdAt = t; }
    public LocalDateTime getUpdatedAt()              { return updatedAt; }
    public void setUpdatedAt(LocalDateTime t)        { this.updatedAt = t; }
    public List<ParticipantEntity> getParticipants() { return participants; }
    public void setParticipants(List<ParticipantEntity> p) { this.participants = p; }
}
