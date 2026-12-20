package com.projecttheme.nutrition.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class NutritionTargetsCalculatorTest {

  private final NutritionTargetsCalculator calculator = new NutritionTargetsCalculator();

  @Test
  void at180PoundsMatchesTheSpecExample() {
    NutritionTargets targets = calculator.calculate(BigDecimal.valueOf(180));

    assertThat(targets.kcal()).isEqualTo(3000);
    assertThat(targets.proteinG()).isEqualTo(180);
    assertThat(targets.carbsG()).isEqualTo(428);
    assertThat(targets.fatG()).isEqualTo(63);
  }

  @Test
  void roundsFractionalPoundsToTheNearestGramAndCalorie() {
    NutritionTargets targets = calculator.calculate(BigDecimal.valueOf(165.4));

    // maintenance = 165.4 * 15 = 2481; kcal = round(2481 + 300) = 2781
    assertThat(targets.kcal()).isEqualTo(2781);
    // protein = round(165.4 * 1.0) = 165
    assertThat(targets.proteinG()).isEqualTo(165);
    // fat = round(165.4 * 0.35) = round(57.89) = 58
    assertThat(targets.fatG()).isEqualTo(58);
    // carbs = round((2781 - 165*4 - 58*9) / 4) = round((2781 - 660 - 522) / 4) = round(399.75) =
    // 400
    assertThat(targets.carbsG()).isEqualTo(400);
  }
}
