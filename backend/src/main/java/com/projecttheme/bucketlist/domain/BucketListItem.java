package com.projecttheme.bucketlist.domain;

import java.time.LocalDate;

public record BucketListItem(long id, String description, boolean done, LocalDate createdDate) {}
