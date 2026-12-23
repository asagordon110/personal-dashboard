package com.projecttheme.goals.adapter.out.persistence;

import com.projecttheme.goals.application.port.out.GoalRepository;
import com.projecttheme.goals.domain.Goal;
import com.projecttheme.goals.domain.LinkedComponent;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class GoalRepositoryAdapter implements GoalRepository {

  private final GoalJpaRepository jpaRepository;

  public GoalRepositoryAdapter(GoalJpaRepository jpaRepository) {
    this.jpaRepository = jpaRepository;
  }

  @Override
  public List<Goal> findAll() {
    return jpaRepository.findAll().stream().map(GoalRepositoryAdapter::toDomain).toList();
  }

  @Override
  public Optional<Goal> findById(long id) {
    return jpaRepository.findById(id).map(GoalRepositoryAdapter::toDomain);
  }

  @Override
  public void updateProgress(long id, int progressPercent) {
    jpaRepository
        .findById(id)
        .ifPresent(entity -> {
          entity.setProgressPercent(progressPercent);
          jpaRepository.save(entity);
        });
  }

  @Override
  public Goal create(String title, LocalDate targetDate, LinkedComponent linkedComponent) {
    GoalJpaEntity entity = new GoalJpaEntity(title, targetDate, linkedComponent);
    return toDomain(jpaRepository.save(entity));
  }

  @Override
  public void complete(long id) {
    jpaRepository
        .findById(id)
        .ifPresent(entity -> {
          entity.setCompleted(true);
          jpaRepository.save(entity);
        });
  }

  @Override
  public List<Goal> findByTargetDateBetween(LocalDate start, LocalDate end) {
    return jpaRepository.findByTargetDateBetween(start, end).stream()
        .map(GoalRepositoryAdapter::toDomain)
        .toList();
  }

  private static Goal toDomain(GoalJpaEntity entity) {
    return new Goal(
        entity.getId(),
        entity.getTitle(),
        entity.getTargetDate(),
        entity.getLinkedComponent(),
        entity.getProgressPercent(),
        entity.isCompleted());
  }
}
