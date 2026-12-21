package com.projecttheme.money.application;

import com.projecttheme.money.application.port.in.GetMoneyStatus;
import com.projecttheme.money.application.port.in.UpdateGroceryCost;
import com.projecttheme.money.application.port.out.MoneyRepository;
import com.projecttheme.money.domain.MoneyStatus;
import java.math.BigDecimal;
import org.springframework.stereotype.Service;

@Service
public class UpdateGroceryCostService implements UpdateGroceryCost {

  private final MoneyRepository moneyRepository;
  private final GetMoneyStatus getMoneyStatus;

  public UpdateGroceryCostService(MoneyRepository moneyRepository, GetMoneyStatus getMoneyStatus) {
    this.moneyRepository = moneyRepository;
    this.getMoneyStatus = getMoneyStatus;
  }

  @Override
  public MoneyStatus updateGroceryCost(BigDecimal newMonthlyCost) {
    if (newMonthlyCost.signum() < 0) {
      throw new IllegalArgumentException("newMonthlyCost must not be negative: " + newMonthlyCost);
    }
    moneyRepository.setMonthlyGroceryCost(newMonthlyCost);
    return getMoneyStatus.getMoneyStatus();
  }
}
