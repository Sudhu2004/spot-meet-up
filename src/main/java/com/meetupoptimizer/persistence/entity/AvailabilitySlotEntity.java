package com.meetupoptimizer.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalTime;

@Entity
@Table(name = "availability_slots")
public class AvailabilitySlotEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "participant_id", nullable = false)
    private ParticipantEntity participant;

    @Column(name = "day_of_week", nullable = false, length = 10)
    private String dayOfWeek;

    @Column(name = "available_from", nullable = false)
    private LocalTime availableFrom;

    @Column(name = "available_until", nullable = false)
    private LocalTime availableUntil;

    public Long getId()                             { return id; }
    public void setId(Long id)                      { this.id = id; }
    public ParticipantEntity getParticipant()        { return participant; }
    public void setParticipant(ParticipantEntity p)  { this.participant = p; }
    public String getDayOfWeek()                    { return dayOfWeek; }
    public void setDayOfWeek(String d)              { this.dayOfWeek = d; }
    public LocalTime getAvailableFrom()             { return availableFrom; }
    public void setAvailableFrom(LocalTime t)       { this.availableFrom = t; }
    public LocalTime getAvailableUntil()            { return availableUntil; }
    public void setAvailableUntil(LocalTime t)      { this.availableUntil = t; }
}
