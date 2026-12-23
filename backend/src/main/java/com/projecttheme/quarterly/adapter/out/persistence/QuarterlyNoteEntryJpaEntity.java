package com.projecttheme.quarterly.adapter.out.persistence;

import com.projecttheme.quarterly.domain.QuarterlyNotePanel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "quarterly_note_entry")
class QuarterlyNoteEntryJpaEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "period_key", nullable = false)
  private String periodKey;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private QuarterlyNotePanel panel;

  @Column(nullable = false)
  private String text;

  @Column(name = "created_at", nullable = false)
  private Instant createdAt;

  protected QuarterlyNoteEntryJpaEntity() {}

  QuarterlyNoteEntryJpaEntity(
      String periodKey, QuarterlyNotePanel panel, String text, Instant createdAt) {
    this.periodKey = periodKey;
    this.panel = panel;
    this.text = text;
    this.createdAt = createdAt;
  }

  String getPeriodKey() {
    return periodKey;
  }

  QuarterlyNotePanel getPanel() {
    return panel;
  }

  String getText() {
    return text;
  }

  Instant getCreatedAt() {
    return createdAt;
  }
}
