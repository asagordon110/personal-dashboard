package com.projecttheme.weekly.adapter.out.persistence;

import com.projecttheme.weekly.domain.WeeklyNotePanel;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

interface WeeklyNoteEntryJpaRepository extends JpaRepository<WeeklyNoteEntryJpaEntity, Long> {

  List<WeeklyNoteEntryJpaEntity> findByWeekStartAndPanelOrderByCreatedAtAsc(
      LocalDate weekStart, WeeklyNotePanel panel);
}
