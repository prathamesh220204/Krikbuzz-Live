package com.krikbuzz.controller;

import org.springframework.web.bind.annotation.*;

import com.krikbuzz.dto.score.ScoreResponse;
import com.krikbuzz.service.LiveScoreService;

@RestController
@RequestMapping("/api/matches")
public class LiveScoreController {

    private final LiveScoreService liveScoreService;

    public LiveScoreController(LiveScoreService liveScoreService) {
        this.liveScoreService = liveScoreService;
    }

    @GetMapping("/{matchId}/score")
    public ScoreResponse getScore(
            @PathVariable Long matchId,
            @RequestParam(defaultValue = "1") Integer innings) {

        return liveScoreService.getScore(matchId, innings);
    }
}