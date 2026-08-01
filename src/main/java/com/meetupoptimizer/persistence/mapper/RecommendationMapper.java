package com.meetupoptimizer.persistence.mapper;

import com.meetupoptimizer.domain.model.ActivityType;
import com.meetupoptimizer.domain.model.Recommendation;
import com.meetupoptimizer.domain.model.RecommendationParticipant;
import com.meetupoptimizer.persistence.entity.RecommendationEntity;
import com.meetupoptimizer.persistence.entity.RecommendationParticipantEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class RecommendationMapper {

    public static Recommendation toDomain(RecommendationEntity e, Map<Long, String> participantNames) {
        if (e == null) return null;
        Recommendation r = new Recommendation();
        r.setId(e.getId());
        r.setRoomId(e.getRoomId());
        r.setDayOfWeek(e.getDayOfWeek());
        r.setMeetingTime(e.getMeetingTime());
        r.setActivityType(ActivityType.valueOf(e.getActivityType()));
        r.setAreaName(e.getAreaName());
        r.setPlaceName(e.getPlaceName());
        r.setPlaceLatitude(e.getPlaceLatitude());
        r.setPlaceLongitude(e.getPlaceLongitude());
        r.setAttendance(e.getAttendance());
        r.setAverageTravel(e.getAverageTravel());
        r.setScore(e.getScore());
        r.setConfidence(e.getConfidence());
        r.setReason(e.getReason());

        if (e.getParticipantDetails() != null) {
            List<RecommendationParticipant> details = new ArrayList<>();
            for (RecommendationParticipantEntity rpe : e.getParticipantDetails()) {
                RecommendationParticipant rp = new RecommendationParticipant();
                rp.setId(rpe.getId());
                rp.setRecommendationId(e.getId());
                rp.setParticipantId(rpe.getParticipantId());
                rp.setParticipantName(participantNames.getOrDefault(rpe.getParticipantId(), "Unknown"));
                rp.setEffectiveScore(rpe.getEffectiveScore());
                rp.setCanAttend(rpe.isCanAttend());
                rp.setTravelMinutes(rpe.getTravelMinutes());
                details.add(rp);
            }
            r.setParticipantDetails(details);
        }
        return r;
    }

    public static RecommendationEntity toEntity(Recommendation r) {
        if (r == null) return null;
        RecommendationEntity e = new RecommendationEntity();
        e.setId(r.getId());
        e.setRoomId(r.getRoomId());
        e.setDayOfWeek(r.getDayOfWeek());
        e.setMeetingTime(r.getMeetingTime());
        e.setActivityType(r.getActivityType().name());
        e.setAreaName(r.getAreaName());
        e.setPlaceName(r.getPlaceName());
        e.setPlaceLatitude(r.getPlaceLatitude());
        e.setPlaceLongitude(r.getPlaceLongitude());
        e.setAttendance(r.getAttendance());
        e.setAverageTravel(r.getAverageTravel());
        e.setScore(r.getScore());
        e.setConfidence(r.getConfidence());
        e.setReason(r.getReason());

        List<RecommendationParticipantEntity> details = new ArrayList<>();
        if (r.getParticipantDetails() != null) {
            for (RecommendationParticipant rp : r.getParticipantDetails()) {
                RecommendationParticipantEntity rpe = new RecommendationParticipantEntity();
                rpe.setRecommendation(e);
                rpe.setParticipantId(rp.getParticipantId());
                rpe.setEffectiveScore(rp.getEffectiveScore());
                rpe.setCanAttend(rp.isCanAttend());
                rpe.setTravelMinutes(rp.getTravelMinutes());
                details.add(rpe);
            }
        }
        e.setParticipantDetails(details);
        return e;
    }
}
