package com.projecttheme.yearly.adapter.out.persistence;

import com.projecttheme.yearly.application.port.out.YearlyWinRepository;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class YearlyWinRepositoryAdapter implements YearlyWinRepository {

  private final YearlyWinJpaRepository jpaRepository;

  public YearlyWinRepositoryAdapter(YearlyWinJpaRepository jpaRepository) {
    this.jpaRepository = jpaRepository;
  }

  @Override
  public List<String> findAllForYear(int year) {
    return jpaRepository.findAllByYearOrderByCreatedAtAsc(year).stream()
        .map(YearlyWinJpaEntity::getText)
        .toList();
  }

  @Override
  public void add(int year, String text) {
    jpaRepository.save(new YearlyWinJpaEntity(year, text));
  }
}
