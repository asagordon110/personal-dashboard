package com.projecttheme.training.adapter.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "training_set")
class TrainingSetJpaEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "session_date", nullable = false)
  private LocalDate sessionDate;

  @Column(name = "exercise_name", nullable = false)
  private String exerciseName;

  @Column(name = "set_number", nullable = false)
  private int setNumber;

  @Column(nullable = false)
  private int reps;

  @Column(name = "weight_lb", nullable = false)
  private BigDecimal weightLb;

  @Column(name = "rep_range_low", nullable = false)
  private int repRangeLow;

  @Column(name = "rep_range_high", nullable = false)
  private int repRangeHigh;

  protected TrainingSetJpaEntity() {}

  TrainingSetJpaEntity(
      LocalDate sessionDate,
      String exerciseName,
      int setNumber,
      int reps,
      BigDecimal weightLb,
      int repRangeLow,
      int repRangeHigh) {
    this.sessionDate = sessionDate;
    this.exerciseName = exerciseName;
    this.setNumber = setNumber;
    this.reps = reps;
    this.weightLb = weightLb;
    this.repRangeLow = repRangeLow;
    this.repRangeHigh = repRangeHigh;
  }

  Long getId() {
    return id;
  }

  LocalDate getSessionDate() {
    return sessionDate;
  }

  String getExerciseName() {
    return exerciseName;
  }

  int getSetNumber() {
    return setNumber;
  }

  int getReps() {
    return reps;
  }

  BigDecimal getWeightLb() {
    return weightLb;
  }

  int getRepRangeLow() {
    return repRangeLow;
  }

  int getRepRangeHigh() {
    return repRangeHigh;
  }
}
