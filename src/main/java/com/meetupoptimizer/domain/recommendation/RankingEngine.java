package com.meetupoptimizer.domain.recommendation;

import java.util.Comparator;
import java.util.List;

public class RankingEngine {

    private static final int TOP_N = 5;

    public List<CandidateScore> rank(List<CandidateScore> scores) {
        return scores.stream()
                .filter(s -> s.getTotalScore() > 0)
                .sorted(Comparator.comparingDouble(CandidateScore::getTotalScore).reversed())
                .limit(TOP_N)
                .toList();
    }
}
