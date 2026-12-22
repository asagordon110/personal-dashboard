package com.projecttheme.bucketlist.adapter.out.persistence;

import com.projecttheme.bucketlist.application.port.out.BucketListRepository;
import com.projecttheme.bucketlist.domain.BucketListItem;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class BucketListRepositoryAdapter implements BucketListRepository {

  private final BucketListItemJpaRepository jpaRepository;

  public BucketListRepositoryAdapter(BucketListItemJpaRepository jpaRepository) {
    this.jpaRepository = jpaRepository;
  }

  @Override
  public List<BucketListItem> findAll() {
    return jpaRepository.findAll().stream().map(BucketListRepositoryAdapter::toDomain).toList();
  }

  @Override
  public Optional<BucketListItem> findById(long id) {
    return jpaRepository.findById(id).map(BucketListRepositoryAdapter::toDomain);
  }

  @Override
  public BucketListItem save(BucketListItem item) {
    BucketListItemJpaEntity saved =
        jpaRepository.save(
            new BucketListItemJpaEntity(item.description(), item.done(), item.createdDate()));
    return toDomain(saved);
  }

  @Override
  public void toggleDone(long id) {
    jpaRepository
        .findById(id)
        .ifPresent(entity -> {
          entity.setDone(!entity.isDone());
          jpaRepository.save(entity);
        });
  }

  private static BucketListItem toDomain(BucketListItemJpaEntity entity) {
    return new BucketListItem(
        entity.getId(), entity.getDescription(), entity.isDone(), entity.getCreatedDate());
  }
}
