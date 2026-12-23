package com.projecttheme.yearly.application.port.in;

import com.projecttheme.yearly.domain.YearlyVisionBoard;

public interface AddYearlyReadingEntry {

  YearlyVisionBoard addYearlyReadingEntry(String text);
}
