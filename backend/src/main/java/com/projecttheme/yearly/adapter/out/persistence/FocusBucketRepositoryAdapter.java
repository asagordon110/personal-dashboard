package com.projecttheme.yearly.adapter.out.persistence;

import com.projecttheme.yearly.application.port.out.FocusBucketRepository;
import com.projecttheme.yearly.domain.FocusBucket;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class FocusBucketRepositoryAdapter implements FocusBucketRepository {

  private final FocusBucketJpaRepository jpaRepository;

  public FocusBucketRepositoryAdapter(FocusBucketJpaRepository jpaRepository) {
    this.jpaRepository = jpaRepository;
  }

  @Override
  public List<FocusBucket> findAllForYear(int year) {
    return jpaRepository.findAllByYearOrderByIdAsc(year).stream()
        .map(FocusBucketRepositoryAdapter::toDomain)
        .toList();
  }

  @Override
  public FocusBucket add(FocusBucket bucket) {
    FocusBucketJpaEntity saved =
        jpaRepository.save(
            new FocusBucketJpaEntity(
                bucket.year(), bucket.title(), bucket.information(), bucket.createdDate()));
    return toDomain(saved);
  }

  private static FocusBucket toDomain(FocusBucketJpaEntity entity) {
    return new FocusBucket(
        entity.getId(),
        entity.getYear(),
        entity.getTitle(),
        entity.getInformation(),
        entity.getCreatedDate());
  }
}
