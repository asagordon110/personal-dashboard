package com.projecttheme.nutrition.adapter.in.web;

import com.projecttheme.nutrition.domain.WeightEntry;
import java.math.BigDecimal;
import java.time.LocalDate;

public record WeightEntryResponse(LocalDate date, BigDecimal weightLb) {

  public static WeightEntryResponse from(WeightEntry entry) {
    return new WeightEntryResponse(entry.date(), entry.weightLb());
  }
}
