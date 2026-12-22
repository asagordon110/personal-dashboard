package com.projecttheme.weekly.adapter.out.persistence;

import com.projecttheme.weekly.application.port.out.WeeklyReviewRepository;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class WeeklyReviewRepositoryAdapter implements WeeklyReviewRepository {

  private final WeeklyReviewJpaRepository weeklyReviewJpaRepository;
  private final WeeklyWinJpaRepository weeklyWinJpaRepository;
  private final Clock clock;

  public WeeklyReviewRepositoryAdapter(
      WeeklyReviewJpaRepository weeklyReviewJpaRepository,
      WeeklyWinJpaRepository weeklyWinJpaRepository,
      Clock clock) {
    this.weeklyReviewJpaRepository = weeklyReviewJpaRepository;
    this.weeklyWinJpaRepository = weeklyWinJpaRepository;
    this.clock = clock;
  }

  @Override
  public Optional<String> findMainFocus(LocalDate weekStart) {
    return weeklyReviewJpaRepository.findById(weekStart).map(WeeklyReviewJpaEntity::getMainFocus);
  }

  @Override
  public void saveMainFocus(LocalDate weekStart, String mainFocus) {
    WeeklyReviewJpaEntity entity = findOrCreate(weekStart);
    entity.setMainFocus(mainFocus);
    weeklyReviewJpaRepository.save(entity);
  }

  @Override
  public Optional<String> findReading(LocalDate weekStart) {
    return weeklyReviewJpaRepository.findById(weekStart).map(WeeklyReviewJpaEntity::getReading);
  }

  @Override
  public void saveReading(LocalDate weekStart, String reading) {
    WeeklyReviewJpaEntity entity = findOrCreate(weekStart);
    entity.setReading(reading);
    weeklyReviewJpaRepository.save(entity);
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

  private WeeklyReviewJpaEntity findOrCreate(LocalDate weekStart) {
    return weeklyReviewJpaRepository
        .findById(weekStart)
        .orElseGet(() -> new WeeklyReviewJpaEntity(weekStart, null, null));
  }
}
