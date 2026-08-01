package com.meetupoptimizer.dto;

import java.util.List;

public class PreferencesRequest {

    private List<PreferenceDto> preferences;

    public List<PreferenceDto> getPreferences()            { return preferences; }
    public void setPreferences(List<PreferenceDto> prefs)  { this.preferences = prefs; }

    public static class PreferenceDto {
        private int priority;
        private String activityType;
        private String locationType;
        private String areaName;
        private String placeName;
        private String placeProviderId;
        private Double placeLatitude;
        private Double placeLongitude;

        public int getPriority()                        { return priority; }
        public void setPriority(int priority)           { this.priority = priority; }
        public String getActivityType()                 { return activityType; }
        public void setActivityType(String a)           { this.activityType = a; }
        public String getLocationType()                 { return locationType; }
        public void setLocationType(String l)           { this.locationType = l; }
        public String getAreaName()                     { return areaName; }
        public void setAreaName(String a)               { this.areaName = a; }
        public String getPlaceName()                    { return placeName; }
        public void setPlaceName(String p)              { this.placeName = p; }
        public String getPlaceProviderId()              { return placeProviderId; }
        public void setPlaceProviderId(String p)        { this.placeProviderId = p; }
        public Double getPlaceLatitude()                { return placeLatitude; }
        public void setPlaceLatitude(Double l)          { this.placeLatitude = l; }
        public Double getPlaceLongitude()               { return placeLongitude; }
        public void setPlaceLongitude(Double l)         { this.placeLongitude = l; }
    }
}
