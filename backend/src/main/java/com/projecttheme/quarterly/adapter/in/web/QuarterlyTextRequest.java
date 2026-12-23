package com.projecttheme.quarterly.adapter.in.web;

import jakarta.validation.constraints.NotBlank;

public record QuarterlyTextRequest(@NotBlank String text) {}
