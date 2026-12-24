package com.krikbuzz.dto.ball;

import java.time.LocalDateTime;

public record BallResponse(

    Long id,
    Long matchId,
    Long seq,
    Integer innings,
    Integer overNumber,
    Integer ballNumber,
    String batter,
    String bowler,
    Integer runs,
    Integer extras,
    Boolean wicket,
    String commentary,
    LocalDateTime createdAt,
    Boolean legalDelivery

) {
}