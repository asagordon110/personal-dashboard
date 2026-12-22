package com.projecttheme.weekly.adapter.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "weekly_win")
class WeeklyWinJpaEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "week_start", nullable = false)
  private LocalDate weekStart;

  @Column(nullable = false)
  private String text;

  @Column(name = "created_at", nullable = false)
  private Instant createdAt;

  protected WeeklyWinJpaEntity() {}

  WeeklyWinJpaEntity(LocalDate weekStart, String text, Instant createdAt) {
    this.weekStart = weekStart;
    this.text = text;
    this.createdAt = createdAt;
  }

  LocalDate getWeekStart() {
    return weekStart;
  }

  String getText() {
    return text;
  }

  Instant getCreatedAt() {
    return createdAt;
  }
}
