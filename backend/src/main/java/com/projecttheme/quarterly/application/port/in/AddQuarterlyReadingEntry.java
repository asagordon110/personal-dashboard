package com.projecttheme.quarterly.application.port.in;

import com.projecttheme.quarterly.domain.QuarterlyReview;

public interface AddQuarterlyReadingEntry {

  QuarterlyReview addQuarterlyReadingEntry(String text);
}
