
package com.krikbuzz.dto.chat;

import java.time.LocalDateTime;

public record ChatResponse(
    Long id,
    Long matchId,
    Long userId,
    String username,
    String message,
    LocalDateTime createdAt
) {}
