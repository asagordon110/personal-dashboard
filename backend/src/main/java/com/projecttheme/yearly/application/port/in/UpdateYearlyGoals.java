package com.projecttheme.yearly.application.port.in;

import com.projecttheme.yearly.domain.YearlyVisionBoard;

public interface UpdateYearlyGoals {

  YearlyVisionBoard updateYearlyGoals(String text);
}
