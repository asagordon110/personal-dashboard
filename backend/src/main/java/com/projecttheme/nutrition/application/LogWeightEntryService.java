package com.projecttheme.nutrition.application;

import com.projecttheme.nutrition.application.port.in.LogWeightEntry;
import com.projecttheme.nutrition.application.port.out.WeightEntryRepository;
import com.projecttheme.nutrition.domain.WeightEntry;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.springframework.stereotype.Service;

@Service
public class LogWeightEntryService implements LogWeightEntry {

  private final WeightEntryRepository weightEntryRepository;

  public LogWeightEntryService(WeightEntryRepository weightEntryRepository) {
    this.weightEntryRepository = weightEntryRepository;
  }

  @Override
  public WeightEntry logWeightEntry(LocalDate date, BigDecimal weightLb) {
    if (weightLb.signum() <= 0) {
      throw new IllegalArgumentException("weightLb must be positive: " + weightLb);
    }
    WeightEntry entry = new WeightEntry(date, weightLb);
    weightEntryRepository.save(entry);
    return entry;
  }
}
