package com.projecttheme.money.adapter.out.persistence;

import com.projecttheme.money.application.port.out.MoneyRepository;
import com.projecttheme.money.domain.FixedCost;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class MoneyRepositoryAdapter implements MoneyRepository {

  private static final long SINGLETON_STATUS_ID = 1L;

  private final MoneyStatusJpaRepository moneyStatusJpaRepository;
  private final FixedCostJpaRepository fixedCostJpaRepository;

  public MoneyRepositoryAdapter(
      MoneyStatusJpaRepository moneyStatusJpaRepository,
      FixedCostJpaRepository fixedCostJpaRepository) {
    this.moneyStatusJpaRepository = moneyStatusJpaRepository;
    this.fixedCostJpaRepository = fixedCostJpaRepository;
  }

  @Override
  public BigDecimal getCurrentSavingsBalance() {
    return statusRow().getCurrentSavingsBalance();
  }

  @Override
  public void setCurrentSavingsBalance(BigDecimal balance) {
    MoneyStatusJpaEntity status = statusRow();
    status.setCurrentSavingsBalance(balance);
    moneyStatusJpaRepository.save(status);
  }

  @Override
  public BigDecimal getMonthlyGroceryCost() {
    return statusRow().getMonthlyGroceryCost();
  }

  @Override
  public void setMonthlyGroceryCost(BigDecimal monthlyCost) {
    MoneyStatusJpaEntity status = statusRow();
    status.setMonthlyGroceryCost(monthlyCost);
    moneyStatusJpaRepository.save(status);
  }

  @Override
  public List<FixedCost> findAllFixedCosts() {
    return fixedCostJpaRepository.findAll().stream().map(MoneyRepositoryAdapter::toDomain).toList();
  }

  @Override
  public void saveFixedCost(FixedCost fixedCost) {
    fixedCostJpaRepository.save(
        new FixedCostJpaEntity(
            fixedCost.name(), fixedCost.monthlyAmount(), fixedCost.endDate().orElse(null)));
  }

  private MoneyStatusJpaEntity statusRow() {
    return moneyStatusJpaRepository
        .findById(SINGLETON_STATUS_ID)
        .orElseThrow(() -> new IllegalStateException("money_status row 1 is missing"));
  }

  private static FixedCost toDomain(FixedCostJpaEntity entity) {
    return new FixedCost(
        entity.getId(),
        entity.getName(),
        entity.getMonthlyAmount(),
        Optional.ofNullable(entity.getEndDate()));
  }
}
