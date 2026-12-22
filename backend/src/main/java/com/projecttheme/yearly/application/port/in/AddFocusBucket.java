package com.projecttheme.yearly.application.port.in;

import com.projecttheme.yearly.domain.YearlyVisionBoard;

public interface AddFocusBucket {

  YearlyVisionBoard addFocusBucket(String title, String information);
}
