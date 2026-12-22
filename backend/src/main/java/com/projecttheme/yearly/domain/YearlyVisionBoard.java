package com.projecttheme.yearly.domain;

import java.util.List;

public record YearlyVisionBoard(
    int year,
    String lifeVision,
    String yearlyGoals,
    String focusNeeded,
    String changesNeeded,
    String reading,
    List<String> wins,
    List<FocusBucket> focusBuckets) {}
