package com.projecttheme.weekly.application.port.in;

import com.projecttheme.weekly.domain.WeeklyReviewSummary;

public interface UpdateWeeklyReading {

  WeeklyReviewSummary updateWeeklyReading(String reading);
}
