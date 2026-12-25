package com.krikbuzz.dto.prediction;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record PredictionRequest(

    @NotNull
    @Min(1)
    @Max(2)
    Integer innings,

    @NotNull
    @Min(1)
    Integer overNumber,

    @NotNull
    @Min(0)
    @Max(100)
    Integer predictedRuns

) {
}