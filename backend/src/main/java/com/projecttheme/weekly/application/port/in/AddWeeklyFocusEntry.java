package com.projecttheme.weekly.application.port.in;

import com.projecttheme.weekly.domain.WeeklyReviewSummary;

public interface AddWeeklyFocusEntry {

  WeeklyReviewSummary addWeeklyFocusEntry(String text);
}
