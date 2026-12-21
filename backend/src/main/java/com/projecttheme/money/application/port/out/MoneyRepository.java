package com.projecttheme.money.application.port.out;

import com.projecttheme.money.domain.FixedCost;
import java.math.BigDecimal;
import java.util.List;

public interface MoneyRepository {

  BigDecimal getCurrentSavingsBalance();

  void setCurrentSavingsBalance(BigDecimal balance);

  BigDecimal getMonthlyGroceryCost();

  void setMonthlyGroceryCost(BigDecimal monthlyCost);

  List<FixedCost> findAllFixedCosts();

  void saveFixedCost(FixedCost fixedCost);
}
