package com.projecttheme.money.domain;

import java.math.BigDecimal;
import java.util.List;

public record MoneyStatus(
    BigDecimal currentSavingsBalance,
    BigDecimal savingsTargetBalance,
    BigDecimal monthlyGroceryCost,
    List<FixedCost> fixedCosts,
    BigDecimal totalActiveMonthlyFixedCosts) {}
