
package com.krikbuzz.dto.match;

import java.time.LocalDateTime;

public record MatchResponse(

    Long id,
    String teamA,
    String teamB,
    String venue,
    String status,
    LocalDateTime startTime

) {
}
