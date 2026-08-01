package com.meetupoptimizer.service;

import com.meetupoptimizer.domain.model.AvailabilitySlot;
import com.meetupoptimizer.domain.model.Participant;
import com.meetupoptimizer.domain.model.Preference;
import com.meetupoptimizer.dto.AnalyticsDto;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.*;

@Service
public class AnalyticsService {

    public AnalyticsDto compute(List<Participant> participants) {
        AnalyticsDto dto = new AnalyticsDto();
        dto.setTotalParticipants(participants.size());
        dto.setCompletedParticipants((int) participants.stream()
                .filter(Participant::hasCompletedAllSteps).count());

        dto.setActivityDistribution(computeActivityDistribution(participants));
        dto.setAreaPopularity(computeAreaPopularity(participants));
        dto.setAvailabilityHeatmap(computeAvailabilityHeatmap(participants));
        return dto;
    }

    private Map<String, Integer> computeActivityDistribution(List<Participant> participants) {
        Map<String, Integer> dist = new LinkedHashMap<>();
        for (Participant p : participants) {
            for (Preference pref : p.getPreferences()) {
                String type = pref.getActivityType().displayName();
                dist.merge(type, 1, Integer::sum);
            }
        }
        return sortByValueDesc(dist);
    }

    private Map<String, Integer> computeAreaPopularity(List<Participant> participants) {
        Map<String, Integer> pop = new LinkedHashMap<>();
        for (Participant p : participants) {
            for (Preference pref : p.getPreferences()) {
                String area = pref.getAreaName();
                if (area != null && !area.isBlank()) {
                    pop.merge(area, 1, Integer::sum);
                }
                String place = pref.getPlaceName();
                if (place != null && !place.isBlank()) {
                    pop.merge(place, 1, Integer::sum);
                }
            }
        }
        return sortByValueDesc(pop);
    }

    private Map<String, Map<String, Integer>> computeAvailabilityHeatmap(List<Participant> participants) {
        // rows = hours (12:00–22:00), cols = days
        String[] hours = {"12:00","13:00","14:00","15:00","16:00","17:00","18:00","19:00","20:00","21:00"};
        Map<String, Map<String, Integer>> heatmap = new LinkedHashMap<>();

        for (String hour : hours) {
            LocalTime time = LocalTime.parse(hour);
            Map<String, Integer> dayCounts = new LinkedHashMap<>();
            Set<String> days = new LinkedHashSet<>();
            for (Participant p : participants) {
                for (AvailabilitySlot slot : p.getAvailabilitySlots()) {
                    days.add(slot.getDayOfWeek());
                }
            }
            for (String day : days) {
                int count = 0;
                for (Participant p : participants) {
                    if (p.isAvailableOn(day, time)) count++;
                }
                dayCounts.put(day, count);
            }
            heatmap.put(hour, dayCounts);
        }
        return heatmap;
    }

    private <K> Map<K, Integer> sortByValueDesc(Map<K, Integer> map) {
        List<Map.Entry<K, Integer>> entries = new ArrayList<>(map.entrySet());
        entries.sort((a, b) -> b.getValue().compareTo(a.getValue()));
        Map<K, Integer> sorted = new LinkedHashMap<>();
        entries.forEach(e -> sorted.put(e.getKey(), e.getValue()));
        return sorted;
    }
}
