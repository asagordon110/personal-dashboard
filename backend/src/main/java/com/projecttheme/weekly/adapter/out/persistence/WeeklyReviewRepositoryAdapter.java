package com.projecttheme.weekly.adapter.out.persistence;

import com.projecttheme.weekly.application.port.out.WeeklyReviewRepository;
import com.projecttheme.weekly.domain.WeeklyNotePanel;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class WeeklyReviewRepositoryAdapter implements WeeklyReviewRepository {

  private final WeeklyNoteEntryJpaRepository noteEntryJpaRepository;
  private final WeeklyWinJpaRepository weeklyWinJpaRepository;
  private final Clock clock;

  public WeeklyReviewRepositoryAdapter(
      WeeklyNoteEntryJpaRepository noteEntryJpaRepository,
      WeeklyWinJpaRepository weeklyWinJpaRepository,
      Clock clock) {
    this.noteEntryJpaRepository = noteEntryJpaRepository;
    this.weeklyWinJpaRepository = weeklyWinJpaRepository;
    this.clock = clock;
  }

  @Override
  public List<String> findNoteEntries(LocalDate weekStart, WeeklyNotePanel panel) {
    return noteEntryJpaRepository
        .findByWeekStartAndPanelOrderByCreatedAtAsc(weekStart, panel)
        .stream()
        .map(WeeklyNoteEntryJpaEntity::getText)
        .toList();
  }

  @Override
  public void addNoteEntry(LocalDate weekStart, WeeklyNotePanel panel, String text) {
    noteEntryJpaRepository.save(
        new WeeklyNoteEntryJpaEntity(weekStart, panel, text, Instant.now(clock)));
  }

  @Override
  public List<String> findWins(LocalDate weekStart) {
    return weeklyWinJpaRepository.findByWeekStartOrderByCreatedAtAsc(weekStart).stream()
        .map(WeeklyWinJpaEntity::getText)
        .toList();
  }

  @Override
  public void addWin(LocalDate weekStart, String text) {
    weeklyWinJpaRepository.save(new WeeklyWinJpaEntity(weekStart, text, Instant.now(clock)));
  }
}
