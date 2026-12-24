package com.krikbuzz.dto.ball;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record BallRequest(

    @NotNull
    @Min(1)
    Long seq,

    @NotNull
    @Min(1)
    Integer innings,

    @NotNull
    @Min(0)
    Integer overNumber,

    @NotNull
    @Min(1)
    Integer ballNumber,

    @NotBlank
    String batter,

    @NotBlank
    String bowler,

    @NotNull
    @Min(0)
    Integer runs,

    @NotNull
    @Min(0)
    Integer extras,

    @NotNull
    Boolean wicket,

    String commentary,
    
    Boolean legalDelivery

) {
}