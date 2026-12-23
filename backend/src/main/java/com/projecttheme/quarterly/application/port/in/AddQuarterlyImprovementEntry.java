package com.projecttheme.quarterly.application.port.in;

import com.projecttheme.quarterly.domain.QuarterlyReview;

public interface AddQuarterlyImprovementEntry {

  QuarterlyReview addQuarterlyImprovementEntry(String text);
}
