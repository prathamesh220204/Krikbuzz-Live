
package com.krikbuzz.dto.match;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MatchRequest(

    @NotBlank(message = "Team A is required")
    String teamA,

    @NotBlank(message = "Team B is required")
    String teamB,

    @NotBlank(message = "Venue is required")
    String venue,

    @NotBlank(message = "Status is required")
    String status,

    @NotNull(message = "Start time is required")
    LocalDateTime startTime

) {
}
