package com.projecttheme.money.adapter.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "money_status")
class MoneyStatusJpaEntity {

  @Id private Long id;

  @Column(name = "current_savings_balance", nullable = false)
  private BigDecimal currentSavingsBalance;

  @Column(name = "monthly_grocery_cost", nullable = false)
  private BigDecimal monthlyGroceryCost;

  protected MoneyStatusJpaEntity() {}

  BigDecimal getCurrentSavingsBalance() {
    return currentSavingsBalance;
  }

  void setCurrentSavingsBalance(BigDecimal currentSavingsBalance) {
    this.currentSavingsBalance = currentSavingsBalance;
  }

  BigDecimal getMonthlyGroceryCost() {
    return monthlyGroceryCost;
  }

  void setMonthlyGroceryCost(BigDecimal monthlyGroceryCost) {
    this.monthlyGroceryCost = monthlyGroceryCost;
  }
}
