package com.projecttheme.yearly.adapter.out.persistence;

import com.projecttheme.yearly.application.port.out.YearlyVisionBoardRepository;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class YearlyVisionBoardRepositoryAdapter implements YearlyVisionBoardRepository {

  private final YearlyVisionBoardJpaRepository jpaRepository;

  public YearlyVisionBoardRepositoryAdapter(YearlyVisionBoardJpaRepository jpaRepository) {
    this.jpaRepository = jpaRepository;
  }

  @Override
  public String getLifeVision(int year) {
    return row(year).map(YearlyVisionBoardJpaEntity::getLifeVision).orElse("");
  }

  @Override
  public void setLifeVision(int year, String text) {
    YearlyVisionBoardJpaEntity entity = rowOrNew(year);
    entity.setLifeVision(text);
    jpaRepository.save(entity);
  }

  @Override
  public String getYearlyGoals(int year) {
    return row(year).map(YearlyVisionBoardJpaEntity::getYearlyGoals).orElse("");
  }

  @Override
  public void setYearlyGoals(int year, String text) {
    YearlyVisionBoardJpaEntity entity = rowOrNew(year);
    entity.setYearlyGoals(text);
    jpaRepository.save(entity);
  }

  @Override
  public String getFocusNeeded(int year) {
    return row(year).map(YearlyVisionBoardJpaEntity::getFocusNeeded).orElse("");
  }

  @Override
  public void setFocusNeeded(int year, String text) {
    YearlyVisionBoardJpaEntity entity = rowOrNew(year);
    entity.setFocusNeeded(text);
    jpaRepository.save(entity);
  }

  @Override
  public String getChangesNeeded(int year) {
    return row(year).map(YearlyVisionBoardJpaEntity::getChangesNeeded).orElse("");
  }

  @Override
  public void setChangesNeeded(int year, String text) {
    YearlyVisionBoardJpaEntity entity = rowOrNew(year);
    entity.setChangesNeeded(text);
    jpaRepository.save(entity);
  }

  @Override
  public String getReading(int year) {
    return row(year).map(YearlyVisionBoardJpaEntity::getReading).orElse("");
  }

  @Override
  public void setReading(int year, String text) {
    YearlyVisionBoardJpaEntity entity = rowOrNew(year);
    entity.setReading(text);
    jpaRepository.save(entity);
  }

  private Optional<YearlyVisionBoardJpaEntity> row(int year) {
    return jpaRepository.findById(year);
  }

  private YearlyVisionBoardJpaEntity rowOrNew(int year) {
    return row(year).orElseGet(() -> new YearlyVisionBoardJpaEntity(year));
  }
}
