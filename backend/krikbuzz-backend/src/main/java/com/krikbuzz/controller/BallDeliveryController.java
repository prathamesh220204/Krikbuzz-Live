package com.krikbuzz.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.krikbuzz.dto.ball.BallRequest;
import com.krikbuzz.dto.ball.BallResponse;
import com.krikbuzz.service.BallDeliveryService;

@RestController
@RequestMapping("/api/matches/{matchId}/balls")
public class BallDeliveryController {

    private final BallDeliveryService ballService;

    public BallDeliveryController(
            BallDeliveryService ballService) {

        this.ballService = ballService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BallResponse addBall(
            @PathVariable Long matchId,
            @Valid @RequestBody BallRequest request) {

        return ballService.saveBall(matchId, request);
    }

    @GetMapping
    public List<BallResponse> getAllBalls(
            @PathVariable Long matchId) {

        return ballService.getAllBalls(matchId);
    }

    @GetMapping("/updates")
    public List<BallResponse> getBallUpdates(
            @PathVariable Long matchId,
            @RequestParam(defaultValue = "0") Long since) {

        return ballService.getBallsSince(matchId, since);
    }
}