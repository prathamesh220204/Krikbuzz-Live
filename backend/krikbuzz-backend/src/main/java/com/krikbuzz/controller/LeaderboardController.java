package com.krikbuzz.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.krikbuzz.dto.leaderboard.LeaderboardResponse;
import com.krikbuzz.service.LeaderboardService;

@RestController
@RequestMapping("/api/leaderboard")
public class LeaderboardController {

    private final LeaderboardService leaderboardService;

    public LeaderboardController(
            LeaderboardService leaderboardService) {
        this.leaderboardService = leaderboardService;
    }

    @GetMapping
    public List<LeaderboardResponse> getLeaderboard() {
        return leaderboardService.getLeaderboard();
    }

    @GetMapping("/top10")
    public List<LeaderboardResponse> getTopTen() {
        return leaderboardService.getTopTen();
    }
}