package com.projecttheme.today.domain;

import com.projecttheme.calendar.domain.CalendarView;
import com.projecttheme.goals.domain.Goal;
import com.projecttheme.nutrition.domain.NutritionTargets;
import com.projecttheme.training.domain.TrainingSet;
import java.time.LocalDate;
import java.util.List;

public record TodaySummary(
    LocalDate date,
    CalendarView calendar,
    List<TrainingSet> todaysTrainingSets,
    NutritionTargets nutritionTargets,
    List<Goal> goals) {}
