package com.meetupoptimizer.domain.model;

public enum TravelMode {
    CAR,
    BIKE,
    METRO,
    BUS,
    WALK;

    public String displayName() {
        return switch (this) {
            case CAR   -> "Car";
            case BIKE  -> "Bike";
            case METRO -> "Metro";
            case BUS   -> "Bus";
            case WALK  -> "Walk";
        };
    }

    /** Approximate km/h for Haversine-based dummy estimates */
    public double speedKmh() {
        return switch (this) {
            case CAR   -> 35.0;
            case BIKE  -> 18.0;
            case METRO -> 28.0;
            case BUS   -> 22.0;
            case WALK  ->  5.0;
        };
    }
}
