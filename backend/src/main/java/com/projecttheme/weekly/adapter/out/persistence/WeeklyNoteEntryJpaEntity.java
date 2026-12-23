package com.projecttheme.weekly.adapter.out.persistence;

import com.projecttheme.weekly.domain.WeeklyNotePanel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "weekly_note_entry")
class WeeklyNoteEntryJpaEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "week_start", nullable = false)
  private LocalDate weekStart;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private WeeklyNotePanel panel;

  @Column(nullable = false)
  private String text;

  @Column(name = "created_at", nullable = false)
  private Instant createdAt;

  protected WeeklyNoteEntryJpaEntity() {}

  WeeklyNoteEntryJpaEntity(
      LocalDate weekStart, WeeklyNotePanel panel, String text, Instant createdAt) {
    this.weekStart = weekStart;
    this.panel = panel;
    this.text = text;
    this.createdAt = createdAt;
  }

  LocalDate getWeekStart() {
    return weekStart;
  }

  WeeklyNotePanel getPanel() {
    return panel;
  }

  String getText() {
    return text;
  }

  Instant getCreatedAt() {
    return createdAt;
  }
}
