package com.projecttheme.quarterly.adapter.in.web;

import com.projecttheme.quarterly.domain.QuarterlyReview;
import java.util.List;

public record QuarterlyReviewResponse(int year, int quarter, String reading, List<String> wins) {

  public static QuarterlyReviewResponse from(QuarterlyReview review) {
    return new QuarterlyReviewResponse(
        review.year(), review.quarter(), review.reading(), review.wins());
  }
}
