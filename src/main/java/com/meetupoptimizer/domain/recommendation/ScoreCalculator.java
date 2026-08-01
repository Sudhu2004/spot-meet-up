package com.meetupoptimizer.domain.recommendation;

import com.meetupoptimizer.domain.model.Participant;

import java.util.ArrayList;
import java.util.List;

public class ScoreCalculator {

    private final TravelAnalyzer  travelAnalyzer;
    private final PreferenceAnalyzer preferenceAnalyzer;

    public ScoreCalculator(TravelAnalyzer travelAnalyzer, PreferenceAnalyzer preferenceAnalyzer) {
        this.travelAnalyzer     = travelAnalyzer;
        this.preferenceAnalyzer = preferenceAnalyzer;
    }

    public CandidateScore calculate(Candidate candidate,
                                    List<Participant> attending,
                                    List<Participant> allParticipants) {
        int total = allParticipants.size();
        if (total == 0) return emptyScore(candidate);

        // Attendance score (0-40)
        double attendanceScore = ((double) attending.size() / total) * 40.0;

        // Per-participant travel + preference scores
        List<CandidateScore.ParticipantTravelInfo> infos = new ArrayList<>();
        double totalTravelScore = 0;
        double totalPrefScore   = 0;
        double totalTravelMins  = 0;

        for (Participant p : attending) {
            int    mins        = travelAnalyzer.estimateMinutes(p, candidate);
            int    comfort     = p.getComfortableTravelMinutes() != null ? p.getComfortableTravelMinutes() : 60;
            double ts          = travelAnalyzer.travelScore(mins, comfort);
            double ps          = preferenceAnalyzer.preferenceScore(p, candidate);
            double combined    = (ts + ps) / 2.0;
            totalTravelScore  += ts;
            totalPrefScore    += ps;
            totalTravelMins   += mins;
            infos.add(new CandidateScore.ParticipantTravelInfo(p.getId(), p.getName(), mins, true, combined));
        }

        // Non-attending participants
        for (Participant p : allParticipants) {
            if (attending.stream().anyMatch(a -> a.getId().equals(p.getId()))) continue;
            infos.add(new CandidateScore.ParticipantTravelInfo(p.getId(), p.getName(), -1, false, 0));
        }

        double avgTravelScore = attending.isEmpty() ? 0 : totalTravelScore / attending.size();
        double avgPrefScore   = attending.isEmpty() ? 0 : totalPrefScore   / attending.size();
        double avgTravelMins  = attending.isEmpty() ? 0 : totalTravelMins  / attending.size();

        // Travel score (0-20), preference score (0-40)
        double travelContrib = (avgTravelScore / 100.0) * 20.0;
        double prefContrib   = (avgPrefScore   / 100.0) * 40.0;
        double totalScore    = attendanceScore + prefContrib + travelContrib;

        return new CandidateScore(candidate, attending, total,
                attendanceScore, prefContrib, travelContrib,
                totalScore, avgTravelMins, infos);
    }

    private CandidateScore emptyScore(Candidate c) {
        return new CandidateScore(c, List.of(), 0, 0, 0, 0, 0, 0, List.of());
    }
}
