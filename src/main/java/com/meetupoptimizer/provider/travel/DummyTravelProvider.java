package com.meetupoptimizer.provider.travel;

import com.meetupoptimizer.domain.model.TravelMode;

/**
 * Uses Haversine formula for straight-line distance, then divides by mode speed.
 * Adds a 1.4× urban detour factor. Good enough for MVP scoring.
 */
public class DummyTravelProvider implements TravelProvider {

    private static final double DETOUR_FACTOR = 1.4;

    @Override
    public TravelEstimate estimate(double fromLat, double fromLng,
                                   double toLat, double toLng,
                                   TravelMode mode) {
        double distKm  = haversineKm(fromLat, fromLng, toLat, toLng) * DETOUR_FACTOR;
        double speedKmh = mode.speedKmh();
        int minutes     = (int) Math.ceil((distKm / speedKmh) * 60);
        return new TravelEstimate(Math.max(5, minutes), distKm);
    }

    private double haversineKm(double lat1, double lon1, double lat2, double lon2) {
        double R  = 6371.0;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                 + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                 * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        return R * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    }
}
