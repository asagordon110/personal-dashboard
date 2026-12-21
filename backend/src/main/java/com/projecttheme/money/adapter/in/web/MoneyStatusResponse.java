package com.projecttheme.money.adapter.in.web;

import com.projecttheme.money.domain.MoneyStatus;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public record MoneyStatusResponse(
    BigDecimal currentSavingsBalance,
    BigDecimal savingsTargetBalance,
    int savingsProgressPercent,
    BigDecimal monthlyGroceryCost,
    List<FixedCostResponse> fixedCosts,
    BigDecimal totalActiveMonthlyFixedCosts) {

  public static MoneyStatusResponse from(MoneyStatus status) {
    int progressPercent =
        status
            .currentSavingsBalance()
            .multiply(BigDecimal.valueOf(100))
            .divide(status.savingsTargetBalance(), 0, RoundingMode.DOWN)
            .min(BigDecimal.valueOf(100))
            .intValue();
    List<FixedCostResponse> fixedCosts =
        status.fixedCosts().stream().map(FixedCostResponse::from).toList();
    return new MoneyStatusResponse(
        status.currentSavingsBalance(),
        status.savingsTargetBalance(),
        progressPercent,
        status.monthlyGroceryCost(),
        fixedCosts,
        status.totalActiveMonthlyFixedCosts());
  }
}
