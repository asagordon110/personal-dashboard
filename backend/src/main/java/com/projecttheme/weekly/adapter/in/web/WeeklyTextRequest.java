package com.projecttheme.weekly.adapter.in.web;

import jakarta.validation.constraints.NotBlank;

public record WeeklyTextRequest(@NotBlank String text) {}
