package com.projecttheme.money.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

public record FixedCost(
    long id, String name, BigDecimal monthlyAmount, Optional<LocalDate> endDate) {}
