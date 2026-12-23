package com.projecttheme.weekly.application.port.in;

import com.projecttheme.weekly.domain.WeeklyReviewSummary;

public interface AddWeeklyTodoEntry {

  WeeklyReviewSummary addWeeklyTodoEntry(String text);
}
