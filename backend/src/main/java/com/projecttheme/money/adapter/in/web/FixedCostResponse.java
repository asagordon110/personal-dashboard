package com.projecttheme.money.adapter.in.web;

import com.projecttheme.money.domain.FixedCost;
import java.math.BigDecimal;
import java.time.LocalDate;

public record FixedCostResponse(long id, String name, BigDecimal monthlyAmount, LocalDate endDate) {

  public static FixedCostResponse from(FixedCost fixedCost) {
    return new FixedCostResponse(
        fixedCost.id(),
        fixedCost.name(),
        fixedCost.monthlyAmount(),
        fixedCost.endDate().orElse(null));
  }
}
