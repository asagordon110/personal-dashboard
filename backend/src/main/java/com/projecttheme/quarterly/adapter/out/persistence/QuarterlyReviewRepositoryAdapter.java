package com.projecttheme.quarterly.adapter.out.persistence;

import com.projecttheme.quarterly.application.port.out.QuarterlyReviewRepository;
import com.projecttheme.quarterly.domain.QuarterlyNotePanel;
import java.time.Instant;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class QuarterlyReviewRepositoryAdapter implements QuarterlyReviewRepository {

  private final QuarterlyNoteEntryJpaRepository noteEntryJpaRepository;
  private final QuarterlyWinJpaRepository winJpaRepository;

  public QuarterlyReviewRepositoryAdapter(
      QuarterlyNoteEntryJpaRepository noteEntryJpaRepository,
      QuarterlyWinJpaRepository winJpaRepository) {
    this.noteEntryJpaRepository = noteEntryJpaRepository;
    this.winJpaRepository = winJpaRepository;
  }

  @Override
  public List<String> findNoteEntries(int year, int quarter, QuarterlyNotePanel panel) {
    return noteEntryJpaRepository
        .findByPeriodKeyAndPanelOrderByCreatedAt(periodKey(year, quarter), panel)
        .stream()
        .map(QuarterlyNoteEntryJpaEntity::getText)
        .toList();
  }

  @Override
  public void addNoteEntry(int year, int quarter, QuarterlyNotePanel panel, String text) {
    noteEntryJpaRepository.save(
        new QuarterlyNoteEntryJpaEntity(periodKey(year, quarter), panel, text, Instant.now()));
  }

  @Override
  public List<String> findWins(int year, int quarter) {
    return winJpaRepository.findByPeriodKeyOrderByCreatedAt(periodKey(year, quarter)).stream()
        .map(QuarterlyWinJpaEntity::getText)
        .toList();
  }

  @Override
  public void addWin(int year, int quarter, String text) {
    winJpaRepository.save(new QuarterlyWinJpaEntity(periodKey(year, quarter), text, Instant.now()));
  }

  private static String periodKey(int year, int quarter) {
    return year + "-Q" + quarter;
  }
}
