package com.projecttheme.quarterly.domain;

import com.projecttheme.goals.domain.Goal;
import java.util.List;

public record QuarterlyReview(
    int year,
    int quarter,
    List<String> readingEntries,
    List<String> improvementEntries,
    List<String> wins,
    List<Goal> goals,
    List<WeeklyTrainingCount> weeklyTrainingCounts) {}
