package com.meetupoptimizer.domain.recommendation;

import com.meetupoptimizer.domain.model.Participant;

import java.util.List;

public class CandidateScore {
    private final Candidate candidate;
    private final List<Participant> attendingParticipants;
    private final int totalParticipants;
    private final double attendanceScore;
    private final double preferenceScore;
    private final double travelScore;
    private final double totalScore;
    private final double averageTravelMinutes;
    private final List<ParticipantTravelInfo> travelInfos;

    public CandidateScore(Candidate candidate,
                          List<Participant> attendingParticipants,
                          int totalParticipants,
                          double attendanceScore,
                          double preferenceScore,
                          double travelScore,
                          double totalScore,
                          double averageTravelMinutes,
                          List<ParticipantTravelInfo> travelInfos) {
        this.candidate            = candidate;
        this.attendingParticipants = attendingParticipants;
        this.totalParticipants    = totalParticipants;
        this.attendanceScore      = attendanceScore;
        this.preferenceScore      = preferenceScore;
        this.travelScore          = travelScore;
        this.totalScore           = totalScore;
        this.averageTravelMinutes = averageTravelMinutes;
        this.travelInfos          = travelInfos;
    }

    public Candidate getCandidate()                          { return candidate; }
    public List<Participant> getAttendingParticipants()      { return attendingParticipants; }
    public int getTotalParticipants()                        { return totalParticipants; }
    public double getAttendanceScore()                       { return attendanceScore; }
    public double getPreferenceScore()                       { return preferenceScore; }
    public double getTravelScore()                           { return travelScore; }
    public double getTotalScore()                            { return totalScore; }
    public double getAverageTravelMinutes()                  { return averageTravelMinutes; }
    public List<ParticipantTravelInfo> getTravelInfos()      { return travelInfos; }

    public double confidence() {
        if (totalParticipants == 0) return 0;
        double attendanceFraction = (double) attendingParticipants.size() / totalParticipants;
        return attendanceFraction * (totalScore / 100.0);
    }

    public record ParticipantTravelInfo(Long participantId, String name, int travelMinutes, boolean canAttend, double score) {}
}
