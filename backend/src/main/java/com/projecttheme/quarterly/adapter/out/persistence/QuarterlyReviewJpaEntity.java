package com.projecttheme.quarterly.adapter.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "quarterly_review")
class QuarterlyReviewJpaEntity {

  @Id
  @Column(name = "period_key")
  private String periodKey;

  @Column(nullable = false)
  private int year;

  @Column(nullable = false)
  private int quarter;

  @Column(columnDefinition = "text")
  private String reading;

  protected QuarterlyReviewJpaEntity() {}

  QuarterlyReviewJpaEntity(String periodKey, int year, int quarter, String reading) {
    this.periodKey = periodKey;
    this.year = year;
    this.quarter = quarter;
    this.reading = reading;
  }

  String getPeriodKey() {
    return periodKey;
  }

  int getYear() {
    return year;
  }

  int getQuarter() {
    return quarter;
  }

  String getReading() {
    return reading;
  }

  void setReading(String reading) {
    this.reading = reading;
  }
}
