package com.projecttheme.goals.adapter.out.persistence;

import com.projecttheme.goals.domain.LinkedComponent;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "goal")
class GoalJpaEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String title;

  @Column(name = "target_date", nullable = false)
  private LocalDate targetDate;

  @Enumerated(EnumType.STRING)
  @Column(name = "linked_component")
  private LinkedComponent linkedComponent;

  @Column(name = "progress_percent", nullable = false)
  private int progressPercent;

  @Column(nullable = false)
  private boolean completed;

  protected GoalJpaEntity() {}

  GoalJpaEntity(String title, LocalDate targetDate, LinkedComponent linkedComponent) {
    this.title = title;
    this.targetDate = targetDate;
    this.linkedComponent = linkedComponent;
    this.progressPercent = 0;
    this.completed = false;
  }

  Long getId() {
    return id;
  }

  String getTitle() {
    return title;
  }

  LocalDate getTargetDate() {
    return targetDate;
  }

  LinkedComponent getLinkedComponent() {
    return linkedComponent;
  }

  int getProgressPercent() {
    return progressPercent;
  }

  void setProgressPercent(int progressPercent) {
    this.progressPercent = progressPercent;
  }

  boolean isCompleted() {
    return completed;
  }

  void setCompleted(boolean completed) {
    this.completed = completed;
  }
}
