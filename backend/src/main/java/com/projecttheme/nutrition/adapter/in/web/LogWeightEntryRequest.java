package com.projecttheme.nutrition.adapter.in.web;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;

public record LogWeightEntryRequest(
    @NotNull LocalDate date, @NotNull @Positive BigDecimal weightLb) {}
