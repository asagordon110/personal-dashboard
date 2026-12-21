package com.projecttheme.money.application.port.in;

import com.projecttheme.money.domain.MoneyStatus;
import java.math.BigDecimal;

public interface UpdateSavingsBalance {

  MoneyStatus updateSavingsBalance(BigDecimal newBalance);
}
