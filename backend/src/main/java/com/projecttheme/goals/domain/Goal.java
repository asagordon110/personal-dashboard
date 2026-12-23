package com.projecttheme.goals.domain;

import java.time.LocalDate;

public record Goal(
    long id,
    String title,
    LocalDate targetDate,
    LinkedComponent linkedComponent,
    int progressPercent,
    boolean completed) {}
