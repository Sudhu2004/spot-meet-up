package com.meetupoptimizer.domain.recommendation;

import com.meetupoptimizer.domain.model.Participant;
import com.meetupoptimizer.domain.model.TravelMode;
import com.meetupoptimizer.provider.travel.TravelProvider;

public class TravelAnalyzer {

    private final TravelProvider travelProvider;

    public TravelAnalyzer(TravelProvider travelProvider) {
        this.travelProvider = travelProvider;
    }

    public int estimateMinutes(Participant participant, Candidate candidate) {
        if (participant.getLatitude() == null || participant.getLongitude() == null) {
            return 30; // default if no location
        }
        if (candidate.getLatitude() == null || candidate.getLongitude() == null) {
            return 25; // default if place has no coordinates
        }

        TravelMode mode = participant.getTravelMode() != null ? participant.getTravelMode() : TravelMode.CAR;
        return travelProvider.estimate(
                participant.getLatitude(), participant.getLongitude(),
                candidate.getLatitude(), candidate.getLongitude(),
                mode
        ).minutes();
    }

    /** Translates raw travel minutes into a 0-100 travel score given the participant's comfort level. */
    public double travelScore(int actualMinutes, int comfortMinutes) {
        if (comfortMinutes <= 0) comfortMinutes = 60;
        double ratio = (double) actualMinutes / comfortMinutes;
        if (ratio <= 1.0)  return 100.0;
        if (ratio <= 1.25) return 80.0;
        if (ratio <= 1.75) return 50.0;
        return 0.0;
    }
}
