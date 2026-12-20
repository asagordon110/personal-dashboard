package com.projecttheme.nutrition.application;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.projecttheme.nutrition.application.port.out.WeightEntryRepository;
import com.projecttheme.nutrition.domain.WeightEntry;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class LogWeightEntryServiceTest {

  @Test
  void savesAValidEntry() {
    RecordingWeightEntryRepository repository = new RecordingWeightEntryRepository();
    LogWeightEntryService service = new LogWeightEntryService(repository);

    WeightEntry saved =
        service.logWeightEntry(LocalDate.of(2026, 12, 20), BigDecimal.valueOf(181.5));

    assertThat(saved.weightLb()).isEqualByComparingTo("181.5");
    assertThat(repository.saved).containsExactly(saved);
  }

  @Test
  void rejectsAZeroOrNegativeWeight() {
    RecordingWeightEntryRepository repository = new RecordingWeightEntryRepository();
    LogWeightEntryService service = new LogWeightEntryService(repository);

    assertThatThrownBy(() -> service.logWeightEntry(LocalDate.of(2026, 12, 20), BigDecimal.ZERO))
        .isInstanceOf(IllegalArgumentException.class);
    assertThatThrownBy(
            () -> service.logWeightEntry(LocalDate.of(2026, 12, 20), BigDecimal.valueOf(-5)))
        .isInstanceOf(IllegalArgumentException.class);
    assertThat(repository.saved).isEmpty();
  }

  private static final class RecordingWeightEntryRepository implements WeightEntryRepository {
    private final List<WeightEntry> saved = new ArrayList<>();

    @Override
    public void save(WeightEntry entry) {
      saved.add(entry);
    }

    @Override
    public Optional<WeightEntry> findLatest() {
      return saved.isEmpty() ? Optional.empty() : Optional.of(saved.get(saved.size() - 1));
    }

    @Override
    public List<WeightEntry> findAll() {
      return List.copyOf(saved);
    }

    @Override
    public List<WeightEntry> findOnOrAfter(LocalDate earliestDate) {
      return List.copyOf(saved);
    }
  }
}
