package com.meetupoptimizer.provider.travel;

import com.meetupoptimizer.domain.model.TravelMode;

public interface TravelProvider {
    TravelEstimate estimate(double fromLat, double fromLng,
                            double toLat,   double toLng,
                            TravelMode mode);
}
