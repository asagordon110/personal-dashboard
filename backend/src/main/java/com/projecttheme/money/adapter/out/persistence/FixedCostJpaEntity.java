package com.projecttheme.money.adapter.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "fixed_cost")
class FixedCostJpaEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String name;

  @Column(name = "monthly_amount", nullable = false)
  private BigDecimal monthlyAmount;

  @Column(name = "end_date")
  private LocalDate endDate;

  protected FixedCostJpaEntity() {}

  FixedCostJpaEntity(String name, BigDecimal monthlyAmount, LocalDate endDate) {
    this.name = name;
    this.monthlyAmount = monthlyAmount;
    this.endDate = endDate;
  }

  Long getId() {
    return id;
  }

  String getName() {
    return name;
  }

  BigDecimal getMonthlyAmount() {
    return monthlyAmount;
  }

  LocalDate getEndDate() {
    return endDate;
  }
}
