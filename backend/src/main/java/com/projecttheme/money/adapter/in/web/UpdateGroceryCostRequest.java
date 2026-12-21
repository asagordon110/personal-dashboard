package com.projecttheme.money.adapter.in.web;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;

public record UpdateGroceryCostRequest(@NotNull @PositiveOrZero BigDecimal monthlyGroceryCost) {}
