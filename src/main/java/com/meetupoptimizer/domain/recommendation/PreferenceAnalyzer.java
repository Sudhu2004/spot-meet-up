package com.meetupoptimizer.domain.recommendation;

import com.meetupoptimizer.domain.model.LocationType;
import com.meetupoptimizer.domain.model.Participant;
import com.meetupoptimizer.domain.model.Preference;

public class PreferenceAnalyzer {

    /**
     * Returns a 0-100 preference score for a participant against a candidate.
     * Matches activity type first, then location (place beats area).
     */
    public double preferenceScore(Participant participant, Candidate candidate) {
        if (participant.getPreferences() == null || participant.getPreferences().isEmpty()) {
            return 10.0;
        }

        double best = 0.0;
        for (Preference pref : participant.getPreferences()) {
            if (pref.getActivityType() != candidate.getActivityType()) continue;

            double locationMatch = locationMatchScore(pref, candidate);
            if (locationMatch > 0) {
                double score = pref.priorityWeight() * locationMatch;
                best = Math.max(best, score);
            }
        }
        return best;
    }

    private double locationMatchScore(Preference pref, Candidate candidate) {
        if (pref.getLocationType() == LocationType.PLACE) {
            if (pref.getPlaceName() != null && candidate.getPlaceName() != null
                    && pref.getPlaceName().equalsIgnoreCase(candidate.getPlaceName())) {
                return 1.0;
            }
            // Place specified but not matching — still partial if area matches
            if (pref.getAreaName() != null && candidate.getAreaName() != null
                    && pref.getAreaName().equalsIgnoreCase(candidate.getAreaName())) {
                return 0.6;
            }
            return 0.0;
        }

        if (pref.getLocationType() == LocationType.AREA) {
            if (pref.getAreaName() != null && candidate.getAreaName() != null
                    && pref.getAreaName().equalsIgnoreCase(candidate.getAreaName())) {
                return 1.0;
            }
            return 0.0;
        }
        return 0.0;
    }
}
