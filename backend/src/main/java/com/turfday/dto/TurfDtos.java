package com.turfday.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.List;

public class TurfDtos {
    public record TurfRequest(
            @NotBlank String name,
            @NotBlank String sportType,
            @NotBlank String location,
            @NotNull Double latitude,
            @NotNull Double longitude,
            @NotNull @DecimalMin("0") BigDecimal priceInINR,
            List<String> features,
            List<String> images,
            @NotNull LocalTime openTime,
            @NotNull LocalTime closeTime
    ) {}
}
