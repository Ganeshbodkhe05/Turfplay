package com.turfday.dto;

import com.turfday.enums.PaymentMode;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class BookingDtos {
    public record BookingRequest(
            @NotNull Long turfId,
            @NotNull LocalDate date,
            @NotNull String timeSlot,
            @NotNull PaymentMode paymentMode
    ) {}
}
