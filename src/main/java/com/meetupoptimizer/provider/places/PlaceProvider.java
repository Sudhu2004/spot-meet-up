package com.meetupoptimizer.provider.places;

import com.meetupoptimizer.domain.model.ActivityType;

import java.util.List;

public interface PlaceProvider {
    List<Place> search(String query);
    List<Place> getByArea(String area);
    List<Place> getByActivityType(ActivityType type);
    List<Place> getAll();
}
