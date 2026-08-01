package com.meetupoptimizer.provider.places;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.meetupoptimizer.domain.model.ActivityType;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class StaticJsonPlaceProvider implements PlaceProvider {

    private static final Logger log = LoggerFactory.getLogger(StaticJsonPlaceProvider.class);

    private final ObjectMapper objectMapper;
    private List<Place> allPlaces = new ArrayList<>();

    public StaticJsonPlaceProvider(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @PostConstruct
    public void load() {
        String[] files = {
            "static/data/restaurants.json",
            "static/data/parks.json",
            "static/data/malls.json",
            "static/data/theatres.json"
        };
        for (String file : files) {
            try {
                ClassPathResource resource = new ClassPathResource(file);
                List<Map<String, Object>> raw = objectMapper.readValue(
                        resource.getInputStream(), new TypeReference<>() {});
                for (Map<String, Object> m : raw) {
                    Place p = new Place();
                    p.setId((String) m.get("id"));
                    p.setName((String) m.get("name"));
                    p.setArea((String) m.get("area"));
                    p.setActivityType(ActivityType.valueOf(((String) m.get("activityType")).toUpperCase()));
                    p.setLatitude(m.get("latitude") != null ? ((Number) m.get("latitude")).doubleValue() : null);
                    p.setLongitude(m.get("longitude") != null ? ((Number) m.get("longitude")).doubleValue() : null);
                    p.setDescription((String) m.get("description"));
                    allPlaces.add(p);
                }
                log.info("Loaded {} places from {}", raw.size(), file);
            } catch (Exception e) {
                log.warn("Could not load {}: {}", file, e.getMessage());
            }
        }
        log.info("Total places loaded: {}", allPlaces.size());
    }

    @Override
    public List<Place> search(String query) {
        if (query == null || query.isBlank()) return allPlaces;
        String q = query.toLowerCase();
        return allPlaces.stream()
                .filter(p -> p.getName().toLowerCase().contains(q)
                          || (p.getArea() != null && p.getArea().toLowerCase().contains(q)))
                .toList();
    }

    @Override
    public List<Place> getByArea(String area) {
        if (area == null || area.isBlank()) return allPlaces;
        return allPlaces.stream()
                .filter(p -> area.equalsIgnoreCase(p.getArea()))
                .toList();
    }

    @Override
    public List<Place> getByActivityType(ActivityType type) {
        return allPlaces.stream()
                .filter(p -> p.getActivityType() == type)
                .toList();
    }

    @Override
    public List<Place> getAll() { return allPlaces; }
}
