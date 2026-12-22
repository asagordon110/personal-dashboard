package com.projecttheme.yearly.adapter.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "yearly_win")
class YearlyWinJpaEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private int year;

  @Column(nullable = false)
  private String text;

  @Column(name = "created_at", nullable = false)
  private Instant createdAt;

  protected YearlyWinJpaEntity() {}

  YearlyWinJpaEntity(int year, String text) {
    this.year = year;
    this.text = text;
    this.createdAt = Instant.now();
  }

  Long getId() {
    return id;
  }

  int getYear() {
    return year;
  }

  String getText() {
    return text;
  }

  Instant getCreatedAt() {
    return createdAt;
  }
}
