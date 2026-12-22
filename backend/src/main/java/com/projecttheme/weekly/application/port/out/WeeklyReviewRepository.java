package com.projecttheme.weekly.application.port.out;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface WeeklyReviewRepository {

  Optional<String> findMainFocus(LocalDate weekStart);

  void saveMainFocus(LocalDate weekStart, String mainFocus);

  Optional<String> findReading(LocalDate weekStart);

  void saveReading(LocalDate weekStart, String reading);

  List<String> findWins(LocalDate weekStart);

  void addWin(LocalDate weekStart, String text);
}
