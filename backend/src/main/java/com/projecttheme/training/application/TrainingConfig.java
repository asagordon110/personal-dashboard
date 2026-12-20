package com.projecttheme.training.application;

import com.projecttheme.training.domain.DeloadSchedule;
import com.projecttheme.training.domain.SplitBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Wires plain domain objects as beans without annotating the domain itself (SPEC.md 6.1). */
@Configuration(proxyBeanMethods = false)
public class TrainingConfig {

  @Bean
  SplitBuilder splitBuilder() {
    return new SplitBuilder();
  }

  @Bean
  DeloadSchedule deloadSchedule() {
    return new DeloadSchedule();
  }
}
