package com.projecttheme.quarterly.adapter.out.persistence;

import com.projecttheme.quarterly.application.port.out.QuarterlyReviewRepository;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class QuarterlyReviewRepositoryAdapter implements QuarterlyReviewRepository {

  private final QuarterlyReviewJpaRepository reviewJpaRepository;
  private final QuarterlyWinJpaRepository winJpaRepository;

  public QuarterlyReviewRepositoryAdapter(
      QuarterlyReviewJpaRepository reviewJpaRepository,
      QuarterlyWinJpaRepository winJpaRepository) {
    this.reviewJpaRepository = reviewJpaRepository;
    this.winJpaRepository = winJpaRepository;
  }

  @Override
  public Optional<String> findReading(int year, int quarter) {
    return reviewJpaRepository
        .findById(periodKey(year, quarter))
        .map(QuarterlyReviewJpaEntity::getReading);
  }

  @Override
  public void saveReading(int year, int quarter, String text) {
    String key = periodKey(year, quarter);
    QuarterlyReviewJpaEntity entity =
        reviewJpaRepository
            .findById(key)
            .orElseGet(() -> new QuarterlyReviewJpaEntity(key, year, quarter, null));
    entity.setReading(text);
    reviewJpaRepository.save(entity);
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
