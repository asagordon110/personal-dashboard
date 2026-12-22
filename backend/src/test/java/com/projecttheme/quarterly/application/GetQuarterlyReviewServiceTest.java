package com.projecttheme.quarterly.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.quarterly.application.port.out.QuarterlyReviewRepository;
import com.projecttheme.quarterly.domain.QuarterlyReview;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class GetQuarterlyReviewServiceTest {

  private static final Clock FIXED_CLOCK =
      Clock.fixed(Instant.parse("2026-12-20T12:00:00Z"), ZoneId.of("America/Chicago"));

  @Test
  void returnsTheCurrentQuartersReadingAndWins() {
    FakeQuarterlyReviewRepository repository = new FakeQuarterlyReviewRepository();
    repository.reading.put(yearQuarterKey(2026, 4), "Reading Atomic Habits");
    repository.wins.put(yearQuarterKey(2026, 4), List.of("Shipped the dashboard"));
    GetQuarterlyReviewService service = new GetQuarterlyReviewService(repository, FIXED_CLOCK);

    QuarterlyReview review = service.getQuarterlyReview();

    assertThat(review.year()).isEqualTo(2026);
    assertThat(review.quarter()).isEqualTo(4);
    assertThat(review.reading()).isEqualTo("Reading Atomic Habits");
    assertThat(review.wins()).containsExactly("Shipped the dashboard");
  }

  @Test
  void defaultsToEmptyReadingAndWinsWhenNoneStoredYet() {
    FakeQuarterlyReviewRepository repository = new FakeQuarterlyReviewRepository();
    GetQuarterlyReviewService service = new GetQuarterlyReviewService(repository, FIXED_CLOCK);

    QuarterlyReview review = service.getQuarterlyReview();

    assertThat(review.reading()).isEmpty();
    assertThat(review.wins()).isEmpty();
  }

  private static String yearQuarterKey(int year, int quarter) {
    return year + "-Q" + quarter;
  }

  static final class FakeQuarterlyReviewRepository implements QuarterlyReviewRepository {
    final java.util.Map<String, String> reading = new java.util.HashMap<>();
    final java.util.Map<String, List<String>> wins = new java.util.HashMap<>();

    @Override
    public Optional<String> findReading(int year, int quarter) {
      return Optional.ofNullable(reading.get(yearQuarterKey(year, quarter)));
    }

    @Override
    public void saveReading(int year, int quarter, String text) {
      reading.put(yearQuarterKey(year, quarter), text);
    }

    @Override
    public List<String> findWins(int year, int quarter) {
      return wins.getOrDefault(yearQuarterKey(year, quarter), List.of());
    }

    @Override
    public void addWin(int year, int quarter, String text) {
      String key = yearQuarterKey(year, quarter);
      List<String> updated = new java.util.ArrayList<>(wins.getOrDefault(key, List.of()));
      updated.add(text);
      wins.put(key, updated);
    }
  }
}
