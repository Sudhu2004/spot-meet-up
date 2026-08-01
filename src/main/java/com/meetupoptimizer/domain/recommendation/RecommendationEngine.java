package com.meetupoptimizer.domain.recommendation;

import com.meetupoptimizer.domain.model.*;
import com.meetupoptimizer.provider.travel.TravelProvider;

import java.util.ArrayList;
import java.util.List;

/**
 * Pure-Java recommendation pipeline. Has zero Spring / JPA / infrastructure dependencies.
 * Input: room + participants (with slots & preferences already loaded).
 * Output: ranked list of Recommendation domain objects.
 */
public class RecommendationEngine {

    private final CandidateGenerator  candidateGenerator;
    private final AvailabilityAnalyzer availabilityAnalyzer;
    private final ScoreCalculator      scoreCalculator;
    private final RankingEngine        rankingEngine;

    public RecommendationEngine(TravelProvider travelProvider) {
        TravelAnalyzer     travelAnalyzer     = new TravelAnalyzer(travelProvider);
        PreferenceAnalyzer preferenceAnalyzer = new PreferenceAnalyzer();

        this.candidateGenerator   = new CandidateGenerator();
        this.availabilityAnalyzer = new AvailabilityAnalyzer();
        this.scoreCalculator      = new ScoreCalculator(travelAnalyzer, preferenceAnalyzer);
        this.rankingEngine        = new RankingEngine();
    }

    public List<Recommendation> generate(Room room, List<Participant> participants) {
        List<Participant> eligible = participants.stream()
                .filter(p -> !p.getPreferences().isEmpty() && !p.getAvailabilitySlots().isEmpty())
                .toList();

        if (eligible.isEmpty()) return List.of();

        List<Candidate> candidates = candidateGenerator.generate(room, eligible);
        if (candidates.isEmpty()) return List.of();

        List<CandidateScore> scores = new ArrayList<>();
        for (Candidate c : candidates) {
            List<Participant> attending = availabilityAnalyzer.getAvailableParticipants(c, eligible);
            if (attending.isEmpty()) continue;
            CandidateScore score = scoreCalculator.calculate(c, attending, eligible);
            scores.add(score);
        }

        List<CandidateScore> ranked = rankingEngine.rank(scores);
        return ranked.stream().map(s -> toRecommendation(s, room.getId())).toList();
    }

    private Recommendation toRecommendation(CandidateScore s, Long roomId) {
        Candidate c = s.getCandidate();
        Recommendation r = new Recommendation();
        r.setRoomId(roomId);
        r.setDayOfWeek(c.getDayOfWeek());
        r.setMeetingTime(c.getTime());
        r.setActivityType(c.getActivityType());
        r.setAreaName(c.getAreaName());
        r.setPlaceName(c.getPlaceName());
        r.setPlaceLatitude(c.getLatitude());
        r.setPlaceLongitude(c.getLongitude());
        r.setAttendance(s.getAttendingParticipants().size());
        r.setAverageTravel(s.getAverageTravelMinutes());
        r.setScore(s.getTotalScore());
        r.setConfidence(s.confidence() * 100);
        r.setReason(buildReason(s));

        List<RecommendationParticipant> details = s.getTravelInfos().stream()
                .map(info -> {
                    RecommendationParticipant rp = new RecommendationParticipant();
                    rp.setParticipantId(info.participantId());
                    rp.setParticipantName(info.name());
                    rp.setCanAttend(info.canAttend());
                    rp.setEffectiveScore(info.score());
                    rp.setTravelMinutes(info.canAttend() ? info.travelMinutes() : 0);
                    return rp;
                })
                .toList();
        r.setParticipantDetails(details);
        return r;
    }

    private String buildReason(CandidateScore s) {
        int attending = s.getAttendingParticipants().size();
        int total     = s.getTotalParticipants();
        return String.format("%d/%d can attend · avg travel %.0f min · score %.1f",
                attending, total, s.getAverageTravelMinutes(), s.getTotalScore());
    }
}
