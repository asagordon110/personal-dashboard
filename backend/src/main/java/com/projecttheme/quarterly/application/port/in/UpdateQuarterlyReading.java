package com.projecttheme.quarterly.application.port.in;

import com.projecttheme.quarterly.domain.QuarterlyReview;

public interface UpdateQuarterlyReading {

  QuarterlyReview updateQuarterlyReading(String text);
}
