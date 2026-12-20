package com.projecttheme.nutrition.application.port.out;

import com.projecttheme.nutrition.domain.WeightEntry;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface WeightEntryRepository {

  void save(WeightEntry entry);

  Optional<WeightEntry> findLatest();

  List<WeightEntry> findAll();

  List<WeightEntry> findOnOrAfter(LocalDate earliestDate);
}
