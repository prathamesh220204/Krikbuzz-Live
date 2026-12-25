
package com.krikbuzz.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.krikbuzz.dto.prediction.PredictionPointsResponse;
import com.krikbuzz.dto.prediction.PredictionRequest;
import com.krikbuzz.dto.prediction.PredictionResponse;

import com.krikbuzz.entity.AppUser;
import com.krikbuzz.entity.BallDelivery;
import com.krikbuzz.entity.CricketMatch;
import com.krikbuzz.entity.Prediction;

import com.krikbuzz.repository.AppUserRepository;
import com.krikbuzz.repository.BallDeliveryRepository;
import com.krikbuzz.repository.CricketMatchRepository;
import com.krikbuzz.repository.PredictionRepository;

@Service
public class PredictionService {

    private final PredictionRepository predictionRepository;
    private final AppUserRepository appUserRepository;
    private final CricketMatchRepository cricketMatchRepository;
    private final BallDeliveryRepository ballDeliveryRepository;

    // Constructor Injection
    public PredictionService(
            PredictionRepository predictionRepository,
            AppUserRepository appUserRepository,
            CricketMatchRepository cricketMatchRepository,
            BallDeliveryRepository ballDeliveryRepository) {

        this.predictionRepository = predictionRepository;
        this.appUserRepository = appUserRepository;
        this.cricketMatchRepository = cricketMatchRepository;
        this.ballDeliveryRepository = ballDeliveryRepository;
    }

    // Settle predictions after an over is completed
    @Transactional
    public List<PredictionPointsResponse> settleOver(
            Long matchId,
            Integer innings,
            Integer overNumber) {

        if (!cricketMatchRepository.existsById(matchId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Match not found"
            );
        }

        // Get all deliveries of the match
        List<BallDelivery> deliveries =
                ballDeliveryRepository.findByMatch_IdOrderBySeqAsc(matchId);

        // Filter deliveries for the requested innings and over
        List<BallDelivery> overDeliveries = deliveries.stream()
                .filter(ball ->
                        ball.getInnings().equals(innings)
                        && ball.getOverNumber().equals(overNumber))
                .toList();

        // Count legal deliveries
        long legalBalls = overDeliveries.stream()
                .filter(ball ->
                        Boolean.TRUE.equals(ball.getLegalDelivery()))
                .count();

        // Check whether the over is completed
        if (legalBalls < 6) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Over is not completed yet"
            );
        }

        // Calculate actual runs
        int actualRuns = overDeliveries.stream()
                .mapToInt(ball ->
                        (ball.getRuns() == null ? 0 : ball.getRuns())
                        + (ball.getExtras() == null ? 0 : ball.getExtras()))
                .sum();

        // Get all predictions for this match
        List<Prediction> predictions =
                predictionRepository.findByMatch_Id(matchId);

        // Calculate points for each prediction
        List<PredictionPointsResponse> results = predictions.stream()
                .filter(prediction ->
                        prediction.getInnings().equals(innings)
                        && prediction.getOverNumber().equals(overNumber))
                .map(prediction -> {

                    // Avoid settling the same prediction twice
                    if (Boolean.TRUE.equals(prediction.getSettled())) {
                        return new PredictionPointsResponse(
                                prediction.getId(),
                                prediction.getPredictedRuns(),
                                prediction.getActualRuns(),
                                prediction.getPoints(),
                                true
                        );
                    }

                    int difference = Math.abs(
                            prediction.getPredictedRuns() - actualRuns
                    );

                    int points;

                    if (difference == 0) {
                        points = 10;
                    } else if (difference == 1) {
                        points = 5;
                    } else if (difference == 2) {
                        points = 3;
                    } else if (difference == 3) {
                        points = 1;
                    } else {
                        points = 0;
                    }

                    // Update prediction
                    prediction.setActualRuns(actualRuns);
                    prediction.setPoints(points);
                    prediction.setSettled(true);

                    predictionRepository.save(prediction);

                    return new PredictionPointsResponse(
                            prediction.getId(),
                            prediction.getPredictedRuns(),
                            actualRuns,
                            points,
                            true
                    );
                })
                .toList();

        return results;
    }

    // Create a new prediction
    @Transactional
    public PredictionResponse createPrediction(
            Long matchId,
            String email,
            PredictionRequest request) {

        // Find user
        AppUser user = appUserRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));

        // Find match
        CricketMatch match = cricketMatchRepository.findById(matchId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Match not found"
                ));

        // Check whether user already predicted this over
        boolean alreadyPredicted =
                predictionRepository
                .existsByUser_IdAndMatch_IdAndInningsAndOverNumber(
                        user.getId(),
                        matchId,
                        request.innings(),
                        request.overNumber()
                );

        if (alreadyPredicted) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "You have already predicted this over"
            );
        }

        // Create prediction
        Prediction prediction = new Prediction();

        prediction.setUser(user);
        prediction.setMatch(match);
        prediction.setInnings(request.innings());
        prediction.setOverNumber(request.overNumber());
        prediction.setPredictedRuns(request.predictedRuns());
        prediction.setPoints(0);

        Prediction saved = predictionRepository.save(prediction);

        return convertToResponse(saved);
    }

    // Get predictions of logged-in user
    public List<PredictionResponse> getMyPredictions(String email) {

        AppUser user = appUserRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));

        return predictionRepository
                .findByUser_IdOrderByCreatedAtDesc(user.getId())
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Get all predictions for a particular match
    public List<PredictionResponse> getMatchPredictions(Long matchId) {

        if (!cricketMatchRepository.existsById(matchId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Match not found"
            );
        }

        return predictionRepository.findByMatch_Id(matchId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Convert Prediction entity into PredictionResponse DTO
    private PredictionResponse convertToResponse(
            Prediction prediction) {

        return new PredictionResponse(
                prediction.getId(),
                prediction.getMatch().getId(),
                prediction.getUser().getUsername(),
                prediction.getInnings(),
                prediction.getOverNumber(),
                prediction.getPredictedRuns(),
                prediction.getPoints(),
                prediction.getCreatedAt()
        );
    }
}
