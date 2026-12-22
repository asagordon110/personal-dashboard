package com.projecttheme.yearly.adapter.in.web;

import jakarta.validation.constraints.NotBlank;

public record AddWinRequest(@NotBlank String text) {}
