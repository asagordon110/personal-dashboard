package com.projecttheme.quarterly.domain;

import java.time.LocalDate;

public record WeeklyTrainingCount(LocalDate weekStart, int daysTrained) {}
