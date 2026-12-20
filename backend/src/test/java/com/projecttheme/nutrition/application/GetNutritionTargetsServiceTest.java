package com.projecttheme.nutrition.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.nutrition.application.port.out.WeightEntryRepository;
import com.projecttheme.nutrition.domain.NutritionTargets;
import com.projecttheme.nutrition.domain.NutritionTargetsCalculator;
import com.projecttheme.nutrition.domain.WeightEntry;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class GetNutritionTargetsServiceTest {

  private final NutritionTargetsCalculator calculator = new NutritionTargetsCalculator();

  @Test
  void usesTheMostRecentlyLoggedWeight() {
    FakeWeightEntryRepository repository = new FakeWeightEntryRepository();
    repository.save(new WeightEntry(LocalDate.of(2026, 12, 1), BigDecimal.valueOf(182)));
    GetNutritionTargetsService service = new GetNutritionTargetsService(repository, calculator);

    NutritionTargets targets = service.getNutritionTargets();

    assertThat(targets).isEqualTo(calculator.calculate(BigDecimal.valueOf(182)));
  }

  @Test
  void fallsBackToTheSpecDefaultWeightWhenNothingIsLogged() {
    FakeWeightEntryRepository repository = new FakeWeightEntryRepository();
    GetNutritionTargetsService service = new GetNutritionTargetsService(repository, calculator);

    NutritionTargets targets = service.getNutritionTargets();

    assertThat(targets).isEqualTo(calculator.calculate(BigDecimal.valueOf(180)));
  }

  private static final class FakeWeightEntryRepository implements WeightEntryRepository {
    private WeightEntry latest;

    @Override
    public void save(WeightEntry entry) {
      this.latest = entry;
    }

    @Override
    public Optional<WeightEntry> findLatest() {
      return Optional.ofNullable(latest);
    }

    @Override
    public List<WeightEntry> findAll() {
      return latest == null ? List.of() : List.of(latest);
    }

    @Override
    public List<WeightEntry> findOnOrAfter(LocalDate earliestDate) {
      return latest == null ? List.of() : List.of(latest);
    }
  }
}
