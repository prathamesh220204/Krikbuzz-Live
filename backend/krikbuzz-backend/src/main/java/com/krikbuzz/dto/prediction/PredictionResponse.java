package com.krikbuzz.dto.prediction;

import java.time.LocalDateTime;

public record PredictionResponse(

    Long id,
    Long matchId,
    String username,
    Integer innings,
    Integer overNumber,
    Integer predictedRuns,
    Integer points,
    LocalDateTime createdAt

) {
}