package com.krikbuzz.dto.prediction;

public record PredictionPointsResponse(
        Long predictionId,
        Integer predictedRuns,
        Integer actualRuns,
        Integer points,
        Boolean settled
) {
}