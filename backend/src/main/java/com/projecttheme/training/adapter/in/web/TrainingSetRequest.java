package com.projecttheme.training.adapter.in.web;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;

public record TrainingSetRequest(
    @NotNull LocalDate date,
    @NotBlank String exerciseName,
    @Positive int setNumber,
    @Positive int reps,
    @NotNull @Positive BigDecimal weightLb,
    @Min(1) int repRangeLow,
    @Min(1) @Max(100) int repRangeHigh) {}
