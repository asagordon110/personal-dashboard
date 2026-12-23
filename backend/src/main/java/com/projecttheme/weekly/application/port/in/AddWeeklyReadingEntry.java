package com.projecttheme.weekly.application.port.in;

import com.projecttheme.weekly.domain.WeeklyReviewSummary;

public interface AddWeeklyReadingEntry {

  WeeklyReviewSummary addWeeklyReadingEntry(String text);
}
