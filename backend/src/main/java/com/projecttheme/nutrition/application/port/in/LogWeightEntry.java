package com.projecttheme.nutrition.application.port.in;

import com.projecttheme.nutrition.domain.WeightEntry;
import java.math.BigDecimal;
import java.time.LocalDate;

public interface LogWeightEntry {

  WeightEntry logWeightEntry(LocalDate date, BigDecimal weightLb);
}
