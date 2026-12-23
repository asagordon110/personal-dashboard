package com.projecttheme.yearly.domain;

import com.projecttheme.goals.domain.Goal;
import java.util.List;

public record YearlyVisionBoard(
    int year,
    List<String> lifeVisionEntries,
    List<String> yearlyGoalEntries,
    List<String> focusNeededEntries,
    List<String> changesNeededEntries,
    List<String> readingEntries,
    List<String> wins,
    List<FocusBucket> focusBuckets,
    List<Goal> goals) {}
