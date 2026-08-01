package com.meetupoptimizer.dto;

import jakarta.validation.constraints.NotBlank;

public class LocationRequest {

    @NotBlank(message = "Location is required")
    private String startLocation;
    private Double latitude;
    private Double longitude;

    public String getStartLocation()              { return startLocation; }
    public void setStartLocation(String l)        { this.startLocation = l; }
    public Double getLatitude()                   { return latitude; }
    public void setLatitude(Double latitude)      { this.latitude = latitude; }
    public Double getLongitude()                  { return longitude; }
    public void setLongitude(Double longitude)    { this.longitude = longitude; }
}
