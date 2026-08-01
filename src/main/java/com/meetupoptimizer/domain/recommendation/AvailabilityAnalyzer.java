package com.meetupoptimizer.domain.recommendation;

import com.meetupoptimizer.domain.model.Participant;

import java.util.List;

public class AvailabilityAnalyzer {

    public List<Participant> getAvailableParticipants(Candidate candidate, List<Participant> all) {
        return all.stream()
                .filter(p -> p.isAvailableOn(candidate.getDayOfWeek(), candidate.getTime()))
                .toList();
    }
}
