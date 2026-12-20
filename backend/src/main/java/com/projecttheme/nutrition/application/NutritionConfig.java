package com.projecttheme.nutrition.application;

import com.projecttheme.nutrition.domain.NutritionTargetsCalculator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Wires plain domain objects as beans without annotating the domain itself (SPEC.md 6.1). */
@Configuration(proxyBeanMethods = false)
public class NutritionConfig {

  @Bean
  NutritionTargetsCalculator nutritionTargetsCalculator() {
    return new NutritionTargetsCalculator();
  }
}
