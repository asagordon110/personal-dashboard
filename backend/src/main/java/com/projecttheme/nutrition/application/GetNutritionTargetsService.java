package com.projecttheme.nutrition.application;

import com.projecttheme.nutrition.application.port.in.GetNutritionTargets;
import com.projecttheme.nutrition.application.port.out.WeightEntryRepository;
import com.projecttheme.nutrition.domain.NutritionTargets;
import com.projecttheme.nutrition.domain.NutritionTargetsCalculator;
import java.math.BigDecimal;
import org.springframework.stereotype.Service;

@Service
public class GetNutritionTargetsService implements GetNutritionTargets {

  // SPEC.md 3: owner profile default starting weight, used until a real weight is logged.
  private static final BigDecimal DEFAULT_WEIGHT_LB = BigDecimal.valueOf(180);

  private final WeightEntryRepository weightEntryRepository;
  private final NutritionTargetsCalculator calculator;

  public GetNutritionTargetsService(
      WeightEntryRepository weightEntryRepository, NutritionTargetsCalculator calculator) {
    this.weightEntryRepository = weightEntryRepository;
    this.calculator = calculator;
  }

  @Override
  public NutritionTargets getNutritionTargets() {
    BigDecimal weightLb =
        weightEntryRepository.findLatest().map(entry -> entry.weightLb()).orElse(DEFAULT_WEIGHT_LB);
    return calculator.calculate(weightLb);
  }
}
