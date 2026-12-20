package com.projecttheme.nutrition.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.nutrition.application.port.out.WeightEntryRepository;
import com.projecttheme.nutrition.domain.WeightEntry;
import com.projecttheme.nutrition.domain.WeightLogSummary;
import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class GetWeightLogServiceTest {

  private static final Clock FIXED_CLOCK =
      Clock.fixed(Instant.parse("2026-12-20T12:00:00Z"), ZoneId.of("America/Chicago"));

  @Test
  void averagesOnlyTheDaysThatHaveEntriesInTheTrailingWeek() {
    InMemoryWeightEntryRepository repository = new InMemoryWeightEntryRepository();
    repository.save(new WeightEntry(LocalDate.of(2026, 12, 14), BigDecimal.valueOf(180)));
    repository.save(new WeightEntry(LocalDate.of(2026, 12, 18), BigDecimal.valueOf(182)));
    // Outside the trailing 7 days (today is 2026-12-20): should not count.
    repository.save(new WeightEntry(LocalDate.of(2026, 11, 1), BigDecimal.valueOf(200)));
    GetWeightLogService service = new GetWeightLogService(repository, FIXED_CLOCK);

    WeightLogSummary summary = service.getWeightLog();

    assertThat(summary.entries()).hasSize(3);
    assertThat(summary.weeklyAverageLb()).contains(BigDecimal.valueOf(181.0).setScale(1));
  }

  @Test
  void hasNoAverageWhenNothingIsLoggedInTheTrailingWeek() {
    InMemoryWeightEntryRepository repository = new InMemoryWeightEntryRepository();
    GetWeightLogService service = new GetWeightLogService(repository, FIXED_CLOCK);

    WeightLogSummary summary = service.getWeightLog();

    assertThat(summary.weeklyAverageLb()).isEmpty();
  }

  private static final class InMemoryWeightEntryRepository implements WeightEntryRepository {
    private final List<WeightEntry> entries = new ArrayList<>();

    @Override
    public void save(WeightEntry entry) {
      entries.add(entry);
    }

    @Override
    public Optional<WeightEntry> findLatest() {
      return entries.stream().max((a, b) -> a.date().compareTo(b.date()));
    }

    @Override
    public List<WeightEntry> findAll() {
      return List.copyOf(entries);
    }

    @Override
    public List<WeightEntry> findOnOrAfter(LocalDate earliestDate) {
      return entries.stream().filter(e -> !e.date().isBefore(earliestDate)).toList();
    }
  }
}
