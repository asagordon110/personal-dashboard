package com.projecttheme.yearly.adapter.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "yearly_vision_board")
class YearlyVisionBoardJpaEntity {

  @Id private Integer year;

  @Column(name = "life_vision")
  private String lifeVision;

  @Column(name = "yearly_goals")
  private String yearlyGoals;

  @Column(name = "focus_needed")
  private String focusNeeded;

  @Column(name = "changes_needed")
  private String changesNeeded;

  private String reading;

  protected YearlyVisionBoardJpaEntity() {}

  YearlyVisionBoardJpaEntity(int year) {
    this.year = year;
  }

  Integer getYear() {
    return year;
  }

  String getLifeVision() {
    return lifeVision;
  }

  void setLifeVision(String lifeVision) {
    this.lifeVision = lifeVision;
  }

  String getYearlyGoals() {
    return yearlyGoals;
  }

  void setYearlyGoals(String yearlyGoals) {
    this.yearlyGoals = yearlyGoals;
  }

  String getFocusNeeded() {
    return focusNeeded;
  }

  void setFocusNeeded(String focusNeeded) {
    this.focusNeeded = focusNeeded;
  }

  String getChangesNeeded() {
    return changesNeeded;
  }

  void setChangesNeeded(String changesNeeded) {
    this.changesNeeded = changesNeeded;
  }

  String getReading() {
    return reading;
  }

  void setReading(String reading) {
    this.reading = reading;
  }
}
