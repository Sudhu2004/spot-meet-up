package com.meetupoptimizer.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import java.util.List;

public class CreateRoomRequest {
    @NotBlank(message = "Room name is required")
    @Size(max = 200)
    private String name;

    @Size(max = 1000)
    private String description;

    @NotEmpty(message = "Select at least one day")
    private List<String> possibleDays;

    @NotEmpty(message = "Select at least one activity type")
    private List<String> activityTypes;

    @Min(1)
    private int expiryDays = 7;

    private String organizerName;
    private String customActivityOptions;

    public String getName()                              { return name; }
    public void setName(String name)                     { this.name = name; }
    public String getDescription()                       { return description; }
    public void setDescription(String description)       { this.description = description; }
    public List<String> getPossibleDays()                { return possibleDays; }
    public void setPossibleDays(List<String> d)          { this.possibleDays = d; }
    public List<String> getActivityTypes()               { return activityTypes; }
    public void setActivityTypes(List<String> a)         { this.activityTypes = a; }
    public int getExpiryDays()                           { return expiryDays; }
    public void setExpiryDays(int expiryDays)            { this.expiryDays = expiryDays; }
    public String getOrganizerName()                     { return organizerName; }
    public void setOrganizerName(String organizerName)   { this.organizerName = organizerName; }
    public String getCustomActivityOptions()             { return customActivityOptions; }
    public void setCustomActivityOptions(String s)       { this.customActivityOptions = s; }
}
