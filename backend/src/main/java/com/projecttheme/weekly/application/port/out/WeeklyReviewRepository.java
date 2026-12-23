package com.projecttheme.weekly.application.port.out;

import com.projecttheme.weekly.domain.WeeklyNotePanel;
import java.time.LocalDate;
import java.util.List;

public interface WeeklyReviewRepository {

  List<String> findNoteEntries(LocalDate weekStart, WeeklyNotePanel panel);

  void addNoteEntry(LocalDate weekStart, WeeklyNotePanel panel, String text);

  List<String> findWins(LocalDate weekStart);

  void addWin(LocalDate weekStart, String text);
}
