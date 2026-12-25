package com.krikbuzz.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.krikbuzz.dto.prediction.PredictionRequest;
import com.krikbuzz.dto.prediction.PredictionResponse;
import com.krikbuzz.entity.AppUser;
import com.krikbuzz.entity.CricketMatch;
import com.krikbuzz.entity.Prediction;
import com.krikbuzz.repository.AppUserRepository;
import com.krikbuzz.repository.CricketMatchRepository;
import com.krikbuzz.repository.PredictionRepository;

@Service
public class PredictionService {

    private final PredictionRepository predictionRepository;
    private final AppUserRepository appUserRepository;
    private final CricketMatchRepository cricketMatchRepository;

    public PredictionService(
            PredictionRepository predictionRepository,
            AppUserRepository appUserRepository,
            CricketMatchRepository cricketMatchRepository) {

        this.predictionRepository = predictionRepository;
        this.appUserRepository = appUserRepository;
        this.cricketMatchRepository = cricketMatchRepository;
    }

    @Transactional
    public PredictionResponse createPrediction(
            Long matchId,
            String email,
            PredictionRequest request) {

        AppUser user = appUserRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));

        CricketMatch match = cricketMatchRepository.findById(matchId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Match not found"
                ));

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