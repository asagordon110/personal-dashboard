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
import java.util.Optional;
import org.junit.jupiter.api.Test;

class AddFixedCostServiceTest {

  @Test
  void savesAValidFixedCostAndReturnsTheRefreshedStatus() {
    FakeMoneyRepository repository = new FakeMoneyRepository();
    GetMoneyStatusService getMoneyStatus =
        new GetMoneyStatusService(repository, Clock.systemDefaultZone());
    AddFixedCostService service = new AddFixedCostService(repository, getMoneyStatus);

    MoneyStatus status = service.addFixedCost("Rent", BigDecimal.valueOf(1301), Optional.empty());

    assertThat(repository.fixedCosts).hasSize(1);
    assertThat(status.fixedCosts()).extracting(FixedCost::name).containsExactly("Rent");
  }

  @Test
  void rejectsABlankName() {
    FakeMoneyRepository repository = new FakeMoneyRepository();
    GetMoneyStatusService getMoneyStatus =
        new GetMoneyStatusService(repository, Clock.systemDefaultZone());
    AddFixedCostService service = new AddFixedCostService(repository, getMoneyStatus);

    assertThatThrownBy(() -> service.addFixedCost("  ", BigDecimal.valueOf(50), Optional.empty()))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void rejectsANonPositiveAmount() {
    FakeMoneyRepository repository = new FakeMoneyRepository();
    GetMoneyStatusService getMoneyStatus =
        new GetMoneyStatusService(repository, Clock.systemDefaultZone());
    AddFixedCostService service = new AddFixedCostService(repository, getMoneyStatus);

    assertThatThrownBy(() -> service.addFixedCost("Electric", BigDecimal.ZERO, Optional.empty()))
        .isInstanceOf(IllegalArgumentException.class);
  }

  private static final class FakeMoneyRepository implements MoneyRepository {
    BigDecimal currentSavingsBalance = BigDecimal.ZERO;
    BigDecimal monthlyGroceryCost = BigDecimal.ZERO;
    List<FixedCost> fixedCosts = new ArrayList<>();
    private long nextId = 1;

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
      fixedCosts.add(
          new FixedCost(
              nextId++, fixedCost.name(), fixedCost.monthlyAmount(), fixedCost.endDate()));
    }
  }
}
