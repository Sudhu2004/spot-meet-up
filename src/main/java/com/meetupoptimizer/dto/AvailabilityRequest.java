package com.meetupoptimizer.dto;

import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public class AvailabilityRequest {

    @NotEmpty(message = "Add at least one availability slot")
    private List<SlotDto> slots;

    public List<SlotDto> getSlots()            { return slots; }
    public void setSlots(List<SlotDto> slots)  { this.slots = slots; }

    public static class SlotDto {
        private String dayOfWeek;
        private String availableFrom;
        private String availableUntil;

        public String getDayOfWeek()                  { return dayOfWeek; }
        public void setDayOfWeek(String d)            { this.dayOfWeek = d; }
        public String getAvailableFrom()              { return availableFrom; }
        public void setAvailableFrom(String t)        { this.availableFrom = t; }
        public String getAvailableUntil()             { return availableUntil; }
        public void setAvailableUntil(String t)       { this.availableUntil = t; }
    }
}
