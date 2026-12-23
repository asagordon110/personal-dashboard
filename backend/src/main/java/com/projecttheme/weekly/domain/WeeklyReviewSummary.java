package com.projecttheme.weekly.domain;

import com.projecttheme.goals.domain.Goal;
import java.time.LocalDate;
import java.util.List;

public record WeeklyReviewSummary(
    LocalDate weekStart,
    List<String> focusEntries,
    List<String> readingEntries,
    List<String> todoEntries,
    List<String> wins,
    List<LocalDate> gymDays,
    List<Goal> goals) {}
