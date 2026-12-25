package com.krikbuzz.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.krikbuzz.dto.prediction.PredictionPointsResponse;
import com.krikbuzz.dto.prediction.PredictionRequest;
import com.krikbuzz.dto.prediction.PredictionResponse;
import com.krikbuzz.service.PredictionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class PredictionController {

    private final PredictionService predictionService;

    public PredictionController(PredictionService predictionService) {
        this.predictionService = predictionService;
    }

    @PostMapping("/matches/{matchId}/predictions")
    @ResponseStatus(HttpStatus.CREATED)
    public PredictionResponse createPrediction(
            @PathVariable Long matchId,
            @Valid @RequestBody PredictionRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {

        return predictionService.createPrediction(
                matchId,
                userDetails.getUsername(),
                request
        );
    }

    @GetMapping("/predictions/my")
    public List<PredictionResponse> getMyPredictions(
            @AuthenticationPrincipal UserDetails userDetails) {

        return predictionService.getMyPredictions(
                userDetails.getUsername()
        );
    }

    @GetMapping("/matches/{matchId}/predictions")
    public List<PredictionResponse> getMatchPredictions(
            @PathVariable Long matchId) {

        return predictionService.getMatchPredictions(matchId);
    }
    
    @PostMapping("/matches/{matchId}/predictions/settle")
    public List<PredictionPointsResponse> settleOver(
            @PathVariable Long matchId,
            @RequestParam Integer innings,
            @RequestParam Integer overNumber) {

        return predictionService.settleOver(
                matchId,
                innings,
                overNumber
        );
    }
    
    
    
    
    
}