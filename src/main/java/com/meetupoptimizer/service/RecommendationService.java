package com.meetupoptimizer.service;

import com.meetupoptimizer.domain.model.Participant;
import com.meetupoptimizer.domain.model.Recommendation;
import com.meetupoptimizer.domain.model.Room;
import com.meetupoptimizer.domain.recommendation.RecommendationEngine;
import com.meetupoptimizer.provider.travel.TravelProvider;
import com.meetupoptimizer.repository.RecommendationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RecommendationService {

    private static final Logger log = LoggerFactory.getLogger(RecommendationService.class);

    private final RecommendationRepository recommendationRepository;
    private final RoomService              roomService;
    private final ParticipantService       participantService;
    private final TravelProvider           travelProvider;

    public RecommendationService(RecommendationRepository recommendationRepository,
                                  RoomService roomService,
                                  ParticipantService participantService,
                                  TravelProvider travelProvider) {
        this.recommendationRepository = recommendationRepository;
        this.roomService              = roomService;
        this.participantService       = participantService;
        this.travelProvider           = travelProvider;
    }

    @Transactional
    public List<Recommendation> triggerUpdate(String roomCode) {
        Room room = roomService.getByCode(roomCode);
        List<Participant> participants = participantService.getByRoomId(room.getId());

        if (participants.isEmpty()) {
            return List.of();
        }

        RecommendationEngine engine = new RecommendationEngine(travelProvider);
        List<Recommendation> fresh  = engine.generate(room, participants);

        // Replace previous recommendations atomically
        recommendationRepository.deleteByRoomId(room.getId());
        if (!fresh.isEmpty()) {
            return recommendationRepository.saveAll(fresh);
        }
        log.debug("No recommendations generated for room {}", roomCode);
        return List.of();
    }

    public List<Recommendation> getForRoom(String roomCode) {
        Room room = roomService.getByCode(roomCode);
        return recommendationRepository.findByRoomId(room.getId());
    }

    public List<Recommendation> getForRoomById(Long roomId) {
        return recommendationRepository.findByRoomId(roomId);
    }
}
