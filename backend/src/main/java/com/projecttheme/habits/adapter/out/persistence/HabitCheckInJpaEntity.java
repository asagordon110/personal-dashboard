package com.projecttheme.habits.adapter.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.LocalDate;

@Entity
@Table(
    name = "habit_check_in",
    uniqueConstraints = @UniqueConstraint(columnNames = {"habit_id", "check_date"}))
class HabitCheckInJpaEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "habit_id", nullable = false)
  private Long habitId;

  @Column(name = "check_date", nullable = false)
  private LocalDate checkDate;

  protected HabitCheckInJpaEntity() {}

  HabitCheckInJpaEntity(Long habitId, LocalDate checkDate) {
    this.habitId = habitId;
    this.checkDate = checkDate;
  }

  Long getId() {
    return id;
  }

  Long getHabitId() {
    return habitId;
  }

  LocalDate getCheckDate() {
    return checkDate;
  }
}
