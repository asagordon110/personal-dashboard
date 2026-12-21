package com.projecttheme.goals.adapter.in.web;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record UpdateGoalProgressRequest(@Min(0) @Max(100) int progressPercent) {}
