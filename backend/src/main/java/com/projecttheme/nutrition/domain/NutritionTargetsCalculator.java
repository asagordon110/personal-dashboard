package com.projecttheme.nutrition.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Starting daily macro targets for a lean bulk (SPEC.md 4.4). Ported from the legacy Python
 * prototype's {@code daily_targets()}; the numbers are starting points, not a prescription, and get
 * adjusted from the weekly weight average in a later step.
 */
public class NutritionTargetsCalculator {

  private static final BigDecimal MAINTENANCE_KCAL_PER_LB = BigDecimal.valueOf(15.0);
  private static final BigDecimal SURPLUS_KCAL = BigDecimal.valueOf(300);
  private static final BigDecimal PROTEIN_G_PER_LB = BigDecimal.valueOf(1.0);
  private static final BigDecimal FAT_G_PER_LB = BigDecimal.valueOf(0.35);
  private static final BigDecimal KCAL_PER_G_PROTEIN = BigDecimal.valueOf(4);
  private static final BigDecimal KCAL_PER_G_FAT = BigDecimal.valueOf(9);
  private static final BigDecimal KCAL_PER_G_CARBS = BigDecimal.valueOf(4);

  public NutritionTargets calculate(BigDecimal weightLb) {
    BigDecimal maintenance = weightLb.multiply(MAINTENANCE_KCAL_PER_LB);
    int kcal = roundToInt(maintenance.add(SURPLUS_KCAL));
    int proteinG = roundToInt(weightLb.multiply(PROTEIN_G_PER_LB));
    int fatG = roundToInt(weightLb.multiply(FAT_G_PER_LB));

    BigDecimal proteinKcal = KCAL_PER_G_PROTEIN.multiply(BigDecimal.valueOf(proteinG));
    BigDecimal fatKcal = KCAL_PER_G_FAT.multiply(BigDecimal.valueOf(fatG));
    BigDecimal remainingKcal = BigDecimal.valueOf(kcal).subtract(proteinKcal).subtract(fatKcal);
    int carbsG =
        Math.max(0, roundToInt(remainingKcal.divide(KCAL_PER_G_CARBS, 10, RoundingMode.HALF_UP)));

    return new NutritionTargets(kcal, proteinG, carbsG, fatG);
  }

  private static int roundToInt(BigDecimal value) {
    return value.setScale(0, RoundingMode.HALF_UP).intValueExact();
  }
}
