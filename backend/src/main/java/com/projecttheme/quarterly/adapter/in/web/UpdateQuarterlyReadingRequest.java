package com.projecttheme.quarterly.adapter.in.web;

import jakarta.validation.constraints.NotNull;

public record UpdateQuarterlyReadingRequest(@NotNull String text) {}
