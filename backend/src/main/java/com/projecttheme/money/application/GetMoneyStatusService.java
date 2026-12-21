package com.projecttheme.money.application;

import com.projecttheme.money.application.port.in.GetMoneyStatus;
import com.projecttheme.money.application.port.out.MoneyRepository;
import com.projecttheme.money.domain.FixedCost;
import com.projecttheme.money.domain.MoneyStatus;
import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GetMoneyStatusService implements GetMoneyStatus {

  // SPEC.md 4.7: the savings goal is to reach $10k, then open high-yield savings and a Roth IRA.
  private static final BigDecimal SAVINGS_TARGET_BALANCE = new BigDecimal("10000.00");

  private final MoneyRepository moneyRepository;
  private final Clock clock;

  public GetMoneyStatusService(MoneyRepository moneyRepository, Clock clock) {
    this.moneyRepository = moneyRepository;
    this.clock = clock;
  }

  @Override
  public MoneyStatus getMoneyStatus() {
    List<FixedCost> fixedCosts = moneyRepository.findAllFixedCosts();
    LocalDate today = LocalDate.now(clock);

    BigDecimal totalActiveMonthlyFixedCosts =
        fixedCosts.stream()
            .filter(cost -> cost.endDate().map(endDate -> !endDate.isBefore(today)).orElse(true))
            .map(FixedCost::monthlyAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

    return new MoneyStatus(
        moneyRepository.getCurrentSavingsBalance(),
        SAVINGS_TARGET_BALANCE,
        moneyRepository.getMonthlyGroceryCost(),
        fixedCosts,
        totalActiveMonthlyFixedCosts);
  }
}
