package com.projecttheme.yearly.adapter.out.persistence;

import com.projecttheme.yearly.domain.YearlyNotePanel;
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
@Table(name = "yearly_note_entry")
class YearlyNoteEntryJpaEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private int year;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private YearlyNotePanel panel;

  @Column(nullable = false)
  private String text;

  @Column(name = "created_at", nullable = false)
  private Instant createdAt;

  protected YearlyNoteEntryJpaEntity() {}

  YearlyNoteEntryJpaEntity(int year, YearlyNotePanel panel, String text, Instant createdAt) {
    this.year = year;
    this.panel = panel;
    this.text = text;
    this.createdAt = createdAt;
  }

  int getYear() {
    return year;
  }

  YearlyNotePanel getPanel() {
    return panel;
  }

  String getText() {
    return text;
  }

  Instant getCreatedAt() {
    return createdAt;
  }
}
