package com.projecttheme.nutrition.adapter.out.persistence;

import com.projecttheme.nutrition.application.port.out.WeightEntryRepository;
import com.projecttheme.nutrition.domain.WeightEntry;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class WeightEntryRepositoryAdapter implements WeightEntryRepository {

  private final WeightEntryJpaRepository jpaRepository;

  public WeightEntryRepositoryAdapter(WeightEntryJpaRepository jpaRepository) {
    this.jpaRepository = jpaRepository;
  }

  @Override
  public void save(WeightEntry entry) {
    WeightEntryJpaEntity jpaEntity =
        jpaRepository
            .findByEntryDate(entry.date())
            .map(existing -> {
              existing.setWeightLb(entry.weightLb());
              return existing;
            })
            .orElseGet(() -> new WeightEntryJpaEntity(entry.date(), entry.weightLb()));
    jpaRepository.save(jpaEntity);
  }

  @Override
  public Optional<WeightEntry> findLatest() {
    return jpaRepository
        .findTopByOrderByEntryDateDesc()
        .map(WeightEntryRepositoryAdapter::toDomain);
  }

  @Override
  public List<WeightEntry> findAll() {
    return jpaRepository.findAllByOrderByEntryDateAsc().stream()
        .map(WeightEntryRepositoryAdapter::toDomain)
        .toList();
  }

  @Override
  public List<WeightEntry> findOnOrAfter(LocalDate earliestDate) {
    return jpaRepository.findByEntryDateGreaterThanEqualOrderByEntryDateAsc(earliestDate).stream()
        .map(WeightEntryRepositoryAdapter::toDomain)
        .toList();
  }

  private static WeightEntry toDomain(WeightEntryJpaEntity entity) {
    return new WeightEntry(entity.getEntryDate(), entity.getWeightLb());
  }
}
