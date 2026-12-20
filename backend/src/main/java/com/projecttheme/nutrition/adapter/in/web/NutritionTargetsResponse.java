package com.projecttheme.nutrition.adapter.in.web;

import com.projecttheme.nutrition.domain.NutritionTargets;

public record NutritionTargetsResponse(int kcal, int proteinG, int carbsG, int fatG) {

  public static NutritionTargetsResponse from(NutritionTargets targets) {
    return new NutritionTargetsResponse(
        targets.kcal(), targets.proteinG(), targets.carbsG(), targets.fatG());
  }
}
