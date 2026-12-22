package com.projecttheme.quarterly.adapter.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "quarterly_win")
class QuarterlyWinJpaEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "period_key", nullable = false)
  private String periodKey;

  @Column(nullable = false)
  private String text;

  @Column(name = "created_at", nullable = false)
  private Instant createdAt;

  protected QuarterlyWinJpaEntity() {}

  QuarterlyWinJpaEntity(String periodKey, String text, Instant createdAt) {
    this.periodKey = periodKey;
    this.text = text;
    this.createdAt = createdAt;
  }

  Long getId() {
    return id;
  }

  String getPeriodKey() {
    return periodKey;
  }

  String getText() {
    return text;
  }

  Instant getCreatedAt() {
    return createdAt;
  }
}
