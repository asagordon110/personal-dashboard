package com.projecttheme.money.application;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.projecttheme.money.application.port.out.MoneyRepository;
import com.projecttheme.money.domain.FixedCost;
import com.projecttheme.money.domain.MoneyStatus;
import java.math.BigDecimal;
import java.time.Clock;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class UpdateGroceryCostServiceTest {

  @Test
  void updatesTheGroceryCostAndReturnsTheRefreshedStatus() {
    FakeMoneyRepository repository = new FakeMoneyRepository();
    GetMoneyStatusService getMoneyStatus =
        new GetMoneyStatusService(repository, Clock.systemDefaultZone());
    UpdateGroceryCostService service = new UpdateGroceryCostService(repository, getMoneyStatus);

    MoneyStatus status = service.updateGroceryCost(BigDecimal.valueOf(450));

    assertThat(repository.monthlyGroceryCost).isEqualByComparingTo("450");
    assertThat(status.monthlyGroceryCost()).isEqualByComparingTo("450");
  }

  @Test
  void rejectsANegativeCost() {
    FakeMoneyRepository repository = new FakeMoneyRepository();
    GetMoneyStatusService getMoneyStatus =
        new GetMoneyStatusService(repository, Clock.systemDefaultZone());
    UpdateGroceryCostService service = new UpdateGroceryCostService(repository, getMoneyStatus);

    assertThatThrownBy(() -> service.updateGroceryCost(BigDecimal.valueOf(-1)))
        .isInstanceOf(IllegalArgumentException.class);
  }

  private static final class FakeMoneyRepository implements MoneyRepository {
    BigDecimal currentSavingsBalance = BigDecimal.ZERO;
    BigDecimal monthlyGroceryCost = BigDecimal.ZERO;
    List<FixedCost> fixedCosts = new ArrayList<>();

    @Override
    public BigDecimal getCurrentSavingsBalance() {
      return currentSavingsBalance;
    }

    @Override
    public void setCurrentSavingsBalance(BigDecimal balance) {
      currentSavingsBalance = balance;
    }

    @Override
    public BigDecimal getMonthlyGroceryCost() {
      return monthlyGroceryCost;
    }

    @Override
    public void setMonthlyGroceryCost(BigDecimal monthlyCost) {
      monthlyGroceryCost = monthlyCost;
    }

    @Override
    public List<FixedCost> findAllFixedCosts() {
      return fixedCosts;
    }

    @Override
    public void saveFixedCost(FixedCost fixedCost) {
      fixedCosts.add(fixedCost);
    }
  }
}
