package com.krikbuzz.service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.krikbuzz.dto.leaderboard.LeaderboardResponse;
import com.krikbuzz.entity.Prediction;
import com.krikbuzz.repository.PredictionRepository;

@Service
public class LeaderboardService {

    private final PredictionRepository predictionRepository;

    public LeaderboardService(PredictionRepository predictionRepository) {
        this.predictionRepository = predictionRepository;
    }

    public List<LeaderboardResponse> getLeaderboard() {

        List<Prediction> predictions = predictionRepository.findAll();

        Map<Long, List<Prediction>> grouped =
                predictions.stream()
                .filter(p -> Boolean.TRUE.equals(p.getSettled()))
                .collect(Collectors.groupingBy(
                        p -> p.getUser().getId()
                ));

        return grouped.entrySet().stream()
                .map(entry -> {
                    List<Prediction> userPredictions = entry.getValue();

                    int totalPoints = userPredictions.stream()
                            .mapToInt(Prediction::getPoints)
                            .sum();

                    String username = userPredictions.get(0)
                            .getUser().getUsername();

                    return new LeaderboardResponse(
                            entry.getKey(),
                            username,
                            totalPoints,
                            userPredictions.size()
                    );
                })
                .sorted(
                    Comparator.comparing(
                        LeaderboardResponse::totalPoints
                    ).reversed()
                )
                .toList();
    }

    public List<LeaderboardResponse> getTopTen() {
        return getLeaderboard().stream()
                .limit(10)
                .toList();
    }
}