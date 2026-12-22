package com.projecttheme.weekly.domain;

import java.time.LocalDate;
import java.util.List;

public record WeeklyReviewSummary(
    LocalDate weekStart,
    String mainFocus,
    String reading,
    List<String> wins,
    List<LocalDate> gymDays) {}
