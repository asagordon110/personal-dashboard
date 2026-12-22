package com.projecttheme.morningbrief.adapter.out.persistence;

import com.projecttheme.morningbrief.application.port.out.BriefDeliveryRepository;
import java.time.Instant;
import java.time.LocalDate;
import org.springframework.stereotype.Component;

@Component
public class BriefDeliveryRepositoryAdapter implements BriefDeliveryRepository {

  private final BriefDeliveryJpaRepository jpaRepository;

  public BriefDeliveryRepositoryAdapter(BriefDeliveryJpaRepository jpaRepository) {
    this.jpaRepository = jpaRepository;
  }

  @Override
  public boolean existsForDate(LocalDate date) {
    return jpaRepository.existsByDeliveryDate(date);
  }

  @Override
  public void recordDelivery(LocalDate date, Instant sentAt) {
    jpaRepository.save(new BriefDeliveryJpaEntity(date, sentAt));
  }
}
