package com.projecttheme.goals.adapter.in.web;

import com.projecttheme.goals.domain.LinkedComponent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record CreateGoalRequest(
    @NotBlank String title, @NotNull LocalDate targetDate, LinkedComponent linkedComponent) {}
