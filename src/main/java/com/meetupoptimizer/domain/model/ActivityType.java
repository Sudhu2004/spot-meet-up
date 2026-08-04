package com.meetupoptimizer.domain.model;

public enum ActivityType {
    FOOD, MOVIE, HANGOUT, GAMES, OTHER;

    public String displayName() {
        return switch (this) {
            case FOOD    -> "Food";
            case MOVIE   -> "Movie";
            case HANGOUT -> "Hangout";
            case GAMES   -> "Games";
            case OTHER   -> "Other";
        };
    }

    public String icon() {
        return switch (this) {
            case FOOD    -> "bi-basket";
            case MOVIE   -> "bi-camera-video";
            case HANGOUT -> "bi-people";
            case GAMES   -> "bi-controller";
            case OTHER   -> "bi-three-dots";
        };
    }
}
