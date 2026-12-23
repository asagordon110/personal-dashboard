package com.projecttheme.yearly.adapter.out.persistence;

import com.projecttheme.yearly.application.port.out.YearlyVisionBoardRepository;
import com.projecttheme.yearly.domain.YearlyNotePanel;
import java.time.Instant;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class YearlyVisionBoardRepositoryAdapter implements YearlyVisionBoardRepository {

  private final YearlyNoteEntryJpaRepository jpaRepository;

  public YearlyVisionBoardRepositoryAdapter(YearlyNoteEntryJpaRepository jpaRepository) {
    this.jpaRepository = jpaRepository;
  }

  @Override
  public List<String> findNoteEntries(int year, YearlyNotePanel panel) {
    return jpaRepository.findByYearAndPanelOrderByCreatedAt(year, panel).stream()
        .map(YearlyNoteEntryJpaEntity::getText)
        .toList();
  }

  @Override
  public void addNoteEntry(int year, YearlyNotePanel panel, String text) {
    jpaRepository.save(new YearlyNoteEntryJpaEntity(year, panel, text, Instant.now()));
  }
}
