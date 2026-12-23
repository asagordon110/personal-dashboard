package com.projecttheme.quarterly.application.port.out;

import com.projecttheme.quarterly.domain.QuarterlyNotePanel;
import java.util.List;

public interface QuarterlyReviewRepository {

  List<String> findNoteEntries(int year, int quarter, QuarterlyNotePanel panel);

  void addNoteEntry(int year, int quarter, QuarterlyNotePanel panel, String text);

  List<String> findWins(int year, int quarter);

  void addWin(int year, int quarter, String text);
}
