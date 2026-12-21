package com.projecttheme.money.application;

import com.projecttheme.money.application.port.in.AddFixedCost;
import com.projecttheme.money.application.port.in.GetMoneyStatus;
import com.projecttheme.money.application.port.out.MoneyRepository;
import com.projecttheme.money.domain.FixedCost;
import com.projecttheme.money.domain.MoneyStatus;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class AddFixedCostService implements AddFixedCost {

  private final MoneyRepository moneyRepository;
  private final GetMoneyStatus getMoneyStatus;

  public AddFixedCostService(MoneyRepository moneyRepository, GetMoneyStatus getMoneyStatus) {
    this.moneyRepository = moneyRepository;
    this.getMoneyStatus = getMoneyStatus;
  }

  @Override
  public MoneyStatus addFixedCost(
      String name, BigDecimal monthlyAmount, Optional<LocalDate> endDate) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("name must not be blank");
    }
    if (monthlyAmount.signum() <= 0) {
      throw new IllegalArgumentException("monthlyAmount must be positive: " + monthlyAmount);
    }
    moneyRepository.saveFixedCost(new FixedCost(0, name, monthlyAmount, endDate));
    return getMoneyStatus.getMoneyStatus();
  }
}
