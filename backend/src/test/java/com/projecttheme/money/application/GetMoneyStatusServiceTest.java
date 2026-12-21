package com.projecttheme.money.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.money.application.port.out.MoneyRepository;
import com.projecttheme.money.domain.FixedCost;
import com.projecttheme.money.domain.MoneyStatus;
import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class GetMoneyStatusServiceTest {

  private static final Clock FIXED_CLOCK =
      Clock.fixed(Instant.parse("2026-12-21T12:00:00Z"), ZoneId.of("America/Chicago"));

  @Test
  void totalsOnlyFixedCostsThatHaveNotEnded() {
    FakeMoneyRepository repository = new FakeMoneyRepository();
    repository.fixedCosts.add(new FixedCost(1, "Rent", BigDecimal.valueOf(1301), Optional.empty()));
    repository.fixedCosts.add(
        new FixedCost(
            2, "YouTube TV", BigDecimal.valueOf(73), Optional.of(LocalDate.of(2026, 2, 1))));
    GetMoneyStatusService service = new GetMoneyStatusService(repository, FIXED_CLOCK);

    MoneyStatus status = service.getMoneyStatus();

    assertThat(status.totalActiveMonthlyFixedCosts()).isEqualByComparingTo("1301.00");
    assertThat(status.fixedCosts()).hasSize(2);
  }

  @Test
  void includesAFixedCostEndingInTheFuture() {
    FakeMoneyRepository repository = new FakeMoneyRepository();
    repository.fixedCosts.add(
        new FixedCost(
            1, "YouTube TV", BigDecimal.valueOf(73), Optional.of(LocalDate.of(2027, 2, 1))));
    GetMoneyStatusService service = new GetMoneyStatusService(repository, FIXED_CLOCK);

    MoneyStatus status = service.getMoneyStatus();

    assertThat(status.totalActiveMonthlyFixedCosts()).isEqualByComparingTo("73.00");
  }

  @Test
  void reportsTheSavingsTargetAndCurrentFigures() {
    FakeMoneyRepository repository = new FakeMoneyRepository();
    repository.currentSavingsBalance = BigDecimal.valueOf(2500);
    repository.monthlyGroceryCost = BigDecimal.valueOf(450);
    GetMoneyStatusService service = new GetMoneyStatusService(repository, FIXED_CLOCK);

    MoneyStatus status = service.getMoneyStatus();

    assertThat(status.currentSavingsBalance()).isEqualByComparingTo("2500");
    assertThat(status.savingsTargetBalance()).isEqualByComparingTo("10000.00");
    assertThat(status.monthlyGroceryCost()).isEqualByComparingTo("450");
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
