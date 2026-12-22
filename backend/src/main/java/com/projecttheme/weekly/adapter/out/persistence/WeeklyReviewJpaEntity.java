package com.projecttheme.weekly.adapter.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "weekly_review")
class WeeklyReviewJpaEntity {

  @Id
  @Column(name = "week_start")
  private LocalDate weekStart;

  @Column(name = "main_focus")
  private String mainFocus;

  private String reading;

  protected WeeklyReviewJpaEntity() {}

  WeeklyReviewJpaEntity(LocalDate weekStart, String mainFocus, String reading) {
    this.weekStart = weekStart;
    this.mainFocus = mainFocus;
    this.reading = reading;
  }

  LocalDate getWeekStart() {
    return weekStart;
  }

  String getMainFocus() {
    return mainFocus;
  }

  void setMainFocus(String mainFocus) {
    this.mainFocus = mainFocus;
  }

  String getReading() {
    return reading;
  }

  void setReading(String reading) {
    this.reading = reading;
  }
}
