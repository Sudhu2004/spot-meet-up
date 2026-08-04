package com.meetupoptimizer.domain.model;

import java.time.LocalTime;

public class AvailabilitySlot {
    private Long id;
    private Long participantId;
    private String dayOfWeek;
    private LocalTime availableFrom;
    private LocalTime availableUntil;

    public AvailabilitySlot() {}

    public AvailabilitySlot(String dayOfWeek, LocalTime availableFrom, LocalTime availableUntil) {
        this.dayOfWeek = dayOfWeek;
        this.availableFrom = availableFrom;
        this.availableUntil = availableUntil;
    }

    public boolean covers(String day, LocalTime time) {
        return dayOfWeek.equalsIgnoreCase(day)
                && !time.isBefore(availableFrom)
                && !time.isAfter(availableUntil);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getParticipantId() { return participantId; }
    public void setParticipantId(Long participantId) { this.participantId = participantId; }

    public String getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(String dayOfWeek) { this.dayOfWeek = dayOfWeek; }

    public LocalTime getAvailableFrom() { return availableFrom; }
    public void setAvailableFrom(LocalTime availableFrom) { this.availableFrom = availableFrom; }

    public LocalTime getAvailableUntil() { return availableUntil; }
    public void setAvailableUntil(LocalTime availableUntil) { this.availableUntil = availableUntil; }
}
