package com.projecttheme.nutrition.application;

import com.projecttheme.nutrition.application.port.in.GetWeightLog;
import com.projecttheme.nutrition.application.port.out.WeightEntryRepository;
import com.projecttheme.nutrition.domain.WeightEntry;
import com.projecttheme.nutrition.domain.WeightLogSummary;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Clock;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class GetWeightLogService implements GetWeightLog {

  private static final int TRAILING_WEEK_DAYS = 7;

  private final WeightEntryRepository weightEntryRepository;
  private final Clock clock;

  public GetWeightLogService(WeightEntryRepository weightEntryRepository, Clock clock) {
    this.weightEntryRepository = weightEntryRepository;
    this.clock = clock;
  }

  @Override
  public WeightLogSummary getWeightLog() {
    List<WeightEntry> allEntries = weightEntryRepository.findAll();

    LocalDate today = LocalDate.now(clock);
    LocalDate trailingWeekStart = today.minusDays(TRAILING_WEEK_DAYS - 1);
    List<WeightEntry> trailingWeek = weightEntryRepository.findOnOrAfter(trailingWeekStart);

    Optional<BigDecimal> weeklyAverageLb =
        trailingWeek.isEmpty() ? Optional.empty() : Optional.of(averageOf(trailingWeek));

    return new WeightLogSummary(allEntries, weeklyAverageLb);
  }

  private static BigDecimal averageOf(List<WeightEntry> entries) {
    BigDecimal sum =
        entries.stream().map(WeightEntry::weightLb).reduce(BigDecimal.ZERO, BigDecimal::add);
    return sum.divide(BigDecimal.valueOf(entries.size()), 1, RoundingMode.HALF_UP);
  }
}
