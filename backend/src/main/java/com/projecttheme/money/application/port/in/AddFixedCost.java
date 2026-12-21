package com.projecttheme.money.application.port.in;

import com.projecttheme.money.domain.MoneyStatus;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

public interface AddFixedCost {

  MoneyStatus addFixedCost(String name, BigDecimal monthlyAmount, Optional<LocalDate> endDate);
}
