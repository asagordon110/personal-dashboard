package com.projecttheme.money.application;

import com.projecttheme.money.application.port.in.GetMoneyStatus;
import com.projecttheme.money.application.port.in.UpdateSavingsBalance;
import com.projecttheme.money.application.port.out.MoneyRepository;
import com.projecttheme.money.domain.MoneyStatus;
import java.math.BigDecimal;
import org.springframework.stereotype.Service;

@Service
public class UpdateSavingsBalanceService implements UpdateSavingsBalance {

  private final MoneyRepository moneyRepository;
  private final GetMoneyStatus getMoneyStatus;

  public UpdateSavingsBalanceService(
      MoneyRepository moneyRepository, GetMoneyStatus getMoneyStatus) {
    this.moneyRepository = moneyRepository;
    this.getMoneyStatus = getMoneyStatus;
  }

  @Override
  public MoneyStatus updateSavingsBalance(BigDecimal newBalance) {
    if (newBalance.signum() < 0) {
      throw new IllegalArgumentException("newBalance must not be negative: " + newBalance);
    }
    moneyRepository.setCurrentSavingsBalance(newBalance);
    return getMoneyStatus.getMoneyStatus();
  }
}
