package com.meetupoptimizer.domain.recommendation;

import com.meetupoptimizer.domain.model.*;

import java.time.LocalTime;
import java.util.*;

public class CandidateGenerator {

    private static final List<LocalTime> TIME_SLOTS = List.of(
            LocalTime.of(12, 0), LocalTime.of(13, 0), LocalTime.of(14, 0),
            LocalTime.of(15, 0), LocalTime.of(16, 0), LocalTime.of(17, 0),
            LocalTime.of(18, 0), LocalTime.of(19, 0), LocalTime.of(20, 0),
            LocalTime.of(21, 0)
    );

    public List<Candidate> generate(Room room, List<Participant> participants) {
        if (participants.isEmpty()) return List.of();

        Set<ActivityLocation> activityLocations = extractActivityLocations(participants, room.getAllowedActivityTypes());
        if (activityLocations.isEmpty()) return List.of();

        List<Candidate> candidates = new ArrayList<>();
        for (String day : room.getPossibleDays()) {
            for (LocalTime time : TIME_SLOTS) {
                for (ActivityLocation al : activityLocations) {
                    candidates.add(new Candidate(
                            day, time,
                            al.activityType(), al.locationType(),
                            al.areaName(), al.placeName(),
                            al.latitude(), al.longitude()
                    ));
                }
            }
        }
        return candidates;
    }

    private Set<ActivityLocation> extractActivityLocations(List<Participant> participants,
                                                           List<ActivityType> allowedTypes) {
        Set<ActivityLocation> result = new LinkedHashSet<>();
        for (Participant p : participants) {
            for (Preference pref : p.getPreferences()) {
                if (allowedTypes == null || allowedTypes.isEmpty()
                        || allowedTypes.contains(pref.getActivityType())) {
                    result.add(new ActivityLocation(
                            pref.getActivityType(), pref.getLocationType(),
                            pref.getAreaName(), pref.getPlaceName(),
                            pref.getPlaceLatitude(), pref.getPlaceLongitude()
                    ));
                }
            }
        }
        return result;
    }

    record ActivityLocation(ActivityType activityType, LocationType locationType,
                            String areaName, String placeName,
                            Double latitude, Double longitude) {}
}
