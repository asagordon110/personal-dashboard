package com.projecttheme.yearly.application.port.out;

import com.projecttheme.yearly.domain.YearlyNotePanel;
import java.util.List;

public interface YearlyVisionBoardRepository {

  List<String> findNoteEntries(int year, YearlyNotePanel panel);

  void addNoteEntry(int year, YearlyNotePanel panel, String text);
}
