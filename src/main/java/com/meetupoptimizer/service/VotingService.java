package com.meetupoptimizer.service;

import com.meetupoptimizer.domain.model.Recommendation;
import com.meetupoptimizer.domain.model.Room;
import com.meetupoptimizer.domain.model.Vote;
import com.meetupoptimizer.dto.VoteRequest;
import com.meetupoptimizer.exception.UnauthorizedException;
import com.meetupoptimizer.repository.VoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class VotingService {

    private final VoteRepository       voteRepository;
    private final RecommendationService recommendationService;
    private final RoomService          roomService;

    public VotingService(VoteRepository voteRepository,
                          RecommendationService recommendationService,
                          RoomService roomService) {
        this.voteRepository        = voteRepository;
        this.recommendationService = recommendationService;
        this.roomService           = roomService;
    }

    @Transactional
    public void submitVote(String roomCode, Long participantId, VoteRequest request) {
        Room room = roomService.getByCode(roomCode);
        if (!room.isVoting()) {
            throw new UnauthorizedException("Voting is not open for this room");
        }

        // Clear previous votes by this participant for this room
        voteRepository.deleteByParticipantIdAndRoomId(participantId, room.getId());

        if (request.getRankedRecommendationIds() != null) {
            int rank = 1;
            for (Long recId : request.getRankedRecommendationIds()) {
                Vote v = new Vote();
                v.setRecommendationId(recId);
                v.setParticipantId(participantId);
                v.setRank(rank++);
                voteRepository.save(v);
            }
        }
    }

    public Map<Long, Integer> getVoteTallies(Long roomId) {
        List<Vote> votes = voteRepository.findByRoomId(roomId);
        Map<Long, Integer> scores = new LinkedHashMap<>();
        for (Vote v : votes) {
            // Borda count: rank 1 = most points
            int points = Math.max(0, 6 - v.getRank()); // up to 5 recommendations
            scores.merge(v.getRecommendationId(), points, Integer::sum);
        }
        return scores.entrySet().stream()
                .sorted(Map.Entry.<Long, Integer>comparingByValue().reversed())
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
                        (a, b) -> a, LinkedHashMap::new));
    }

    public List<Vote> getVotesByParticipant(Long participantId) {
        return voteRepository.findByParticipantId(participantId);
    }

    public List<Recommendation> getRankedRecommendations(String roomCode) {
        Room room = roomService.getByCode(roomCode);
        List<Recommendation> recs = recommendationService.getForRoomById(room.getId());
        Map<Long, Integer> tallies = getVoteTallies(room.getId());

        return recs.stream()
                .sorted(Comparator.comparingInt(
                        r -> -tallies.getOrDefault(r.getId(), 0)))
                .collect(Collectors.toList());
    }
}
