package com.projecttheme.bucketlist.adapter.in.web;

import jakarta.validation.constraints.NotBlank;

public record AddBucketListItemRequest(@NotBlank String description) {}
