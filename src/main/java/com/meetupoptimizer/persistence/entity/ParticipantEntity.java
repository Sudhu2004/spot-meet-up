package com.meetupoptimizer.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "participants")
public class ParticipantEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    private RoomEntity room;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(name = "start_location", length = 300)
    private String startLocation;

    private Double latitude;
    private Double longitude;

    @Column(name = "travel_mode", length = 20)
    private String travelMode;

    @Column(name = "comfortable_travel_minutes")
    private Integer comfortableTravelMinutes;

    @Column(name = "edit_token", nullable = false, unique = true, length = 64)
    private String editToken;

    @Column(name = "step_completed", nullable = false)
    private int stepCompleted;

    @Column(name = "is_left", nullable = false)
    private boolean left = false;

    @Column(name = "leave_message", columnDefinition = "TEXT")
    private String leaveMessage;

    @Column(name = "left_at")
    private LocalDateTime leftAt;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "participant", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AvailabilitySlotEntity> availabilitySlots = new ArrayList<>();

    @OneToMany(mappedBy = "participant", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("priority ASC")
    private List<PreferenceEntity> preferences = new ArrayList<>();

    @PrePersist  void onCreate() { createdAt = updatedAt = LocalDateTime.now(); }
    @PreUpdate   void onUpdate() { updatedAt = LocalDateTime.now(); }

    public Long getId()                                          { return id; }
    public void setId(Long id)                                   { this.id = id; }
    public RoomEntity getRoom()                                  { return room; }
    public void setRoom(RoomEntity room)                         { this.room = room; }
    public String getName()                                      { return name; }
    public void setName(String name)                             { this.name = name; }
    public String getStartLocation()                             { return startLocation; }
    public void setStartLocation(String l)                       { this.startLocation = l; }
    public Double getLatitude()                                  { return latitude; }
    public void setLatitude(Double latitude)                     { this.latitude = latitude; }
    public Double getLongitude()                                 { return longitude; }
    public void setLongitude(Double longitude)                   { this.longitude = longitude; }
    public String getTravelMode()                                { return travelMode; }
    public void setTravelMode(String travelMode)                 { this.travelMode = travelMode; }
    public Integer getComfortableTravelMinutes()                 { return comfortableTravelMinutes; }
    public void setComfortableTravelMinutes(Integer m)           { this.comfortableTravelMinutes = m; }
    public String getEditToken()                                 { return editToken; }
    public void setEditToken(String editToken)                   { this.editToken = editToken; }
    public int getStepCompleted()                                { return stepCompleted; }
    public void setStepCompleted(int s)                          { this.stepCompleted = s; }
    public boolean isLeft()                                      { return left; }
    public void setLeft(boolean left)                            { this.left = left; }
    public String getLeaveMessage()                              { return leaveMessage; }
    public void setLeaveMessage(String leaveMessage)             { this.leaveMessage = leaveMessage; }
    public LocalDateTime getLeftAt()                             { return leftAt; }
    public void setLeftAt(LocalDateTime leftAt)                  { this.leftAt = leftAt; }
    public LocalDateTime getCreatedAt()                          { return createdAt; }
    public void setCreatedAt(LocalDateTime t)                    { this.createdAt = t; }
    public LocalDateTime getUpdatedAt()                          { return updatedAt; }
    public void setUpdatedAt(LocalDateTime t)                    { this.updatedAt = t; }
    public List<AvailabilitySlotEntity> getAvailabilitySlots()   { return availabilitySlots; }
    public void setAvailabilitySlots(List<AvailabilitySlotEntity> s) { this.availabilitySlots = s; }
    public List<PreferenceEntity> getPreferences()               { return preferences; }
    public void setPreferences(List<PreferenceEntity> p)         { this.preferences = p; }
}
