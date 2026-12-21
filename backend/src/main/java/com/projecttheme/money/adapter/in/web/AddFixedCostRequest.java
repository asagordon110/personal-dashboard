package com.projecttheme.money.adapter.in.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;

public record AddFixedCostRequest(
    @NotBlank String name, @NotNull @Positive BigDecimal monthlyAmount, LocalDate endDate) {}
