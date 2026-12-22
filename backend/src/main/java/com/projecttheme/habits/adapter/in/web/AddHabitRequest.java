package com.projecttheme.habits.adapter.in.web;

import jakarta.validation.constraints.NotBlank;

public record AddHabitRequest(@NotBlank String name) {}
