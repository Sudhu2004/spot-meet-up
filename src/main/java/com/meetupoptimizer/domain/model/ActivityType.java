package com.meetupoptimizer.domain.model;

public enum ActivityType {
    FOOD,
    MOVIE,
    HANGOUT,
    OTHER;

    public String displayName() {
        return switch (this) {
            case FOOD    -> "Food";
            case MOVIE   -> "Movie";
            case HANGOUT -> "Hangout";
            case OTHER   -> "Other";
        };
    }
}
