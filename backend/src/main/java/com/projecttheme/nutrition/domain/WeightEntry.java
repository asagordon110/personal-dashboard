package com.projecttheme.nutrition.domain;

import java.math.BigDecimal;
import java.time.LocalDate;

public record WeightEntry(LocalDate date, BigDecimal weightLb) {}
