package com.krikbuzz.dto.score;

public record ScoreResponse(

    Long matchId,
    String teamA,
    String teamB,
    Integer innings,
    Integer runs,
    Integer wickets,
    Integer extras,
    Integer legalBalls,
    String overs,
    Integer totalDeliveries

) {
}