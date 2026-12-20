package com.projecttheme.nutrition.adapter.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "weight_log")
class WeightEntryJpaEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "entry_date", nullable = false, unique = true)
  private LocalDate entryDate;

  @Column(name = "weight_lb", nullable = false)
  private BigDecimal weightLb;

  protected WeightEntryJpaEntity() {}

  WeightEntryJpaEntity(LocalDate entryDate, BigDecimal weightLb) {
    this.entryDate = entryDate;
    this.weightLb = weightLb;
  }

  Long getId() {
    return id;
  }

  LocalDate getEntryDate() {
    return entryDate;
  }

  BigDecimal getWeightLb() {
    return weightLb;
  }

  void setWeightLb(BigDecimal weightLb) {
    this.weightLb = weightLb;
  }
}
