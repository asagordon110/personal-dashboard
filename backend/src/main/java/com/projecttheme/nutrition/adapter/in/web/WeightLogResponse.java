package com.projecttheme.nutrition.adapter.in.web;

import com.projecttheme.nutrition.domain.WeightLogSummary;
import java.math.BigDecimal;
import java.util.List;

public record WeightLogResponse(List<WeightEntryResponse> entries, BigDecimal weeklyAverageLb) {

  public static WeightLogResponse from(WeightLogSummary summary) {
    List<WeightEntryResponse> entries =
        summary.entries().stream().map(WeightEntryResponse::from).toList();
    return new WeightLogResponse(entries, summary.weeklyAverageLb().orElse(null));
  }
}
