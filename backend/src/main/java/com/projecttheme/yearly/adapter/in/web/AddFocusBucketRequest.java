package com.projecttheme.yearly.adapter.in.web;

import jakarta.validation.constraints.NotBlank;

public record AddFocusBucketRequest(@NotBlank String title, String information) {}
