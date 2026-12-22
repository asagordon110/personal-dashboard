package com.projecttheme.quarterly.application.port.out;

import java.util.List;
import java.util.Optional;

public interface QuarterlyReviewRepository {

  Optional<String> findReading(int year, int quarter);

  void saveReading(int year, int quarter, String text);

  List<String> findWins(int year, int quarter);

  void addWin(int year, int quarter, String text);
}
