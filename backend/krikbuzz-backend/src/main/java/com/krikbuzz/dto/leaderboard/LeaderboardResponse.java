package com.krikbuzz.dto.leaderboard;

public record LeaderboardResponse(
        Long userId,
        String username,
        Integer totalPoints,
        Integer totalPredictions
) {
}