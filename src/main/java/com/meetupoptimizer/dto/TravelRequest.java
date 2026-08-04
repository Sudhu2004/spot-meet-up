package com.meetupoptimizer.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class TravelRequest {

    @NotBlank(message = "Travel mode is required")
    private String travelMode;

    @Min(value = 5, message = "Travel time must be at least 5 minutes")
    private int comfortableTravelMinutes = 60;

    public String getTravelMode()                       { return travelMode; }
    public void setTravelMode(String travelMode)        { this.travelMode = travelMode; }
    public int getComfortableTravelMinutes()            { return comfortableTravelMinutes; }
    public void setComfortableTravelMinutes(int m)      { this.comfortableTravelMinutes = m; }
}
