package com.projecttheme.yearly.application;

import com.projecttheme.yearly.application.port.out.YearlyVisionBoardRepository;
import com.projecttheme.yearly.domain.YearlyNotePanel;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class FakeYearlyVisionBoardRepository implements YearlyVisionBoardRepository {

  private final Map<Integer, Map<YearlyNotePanel, List<String>>> entriesByYear = new HashMap<>();

  @Override
  public List<String> findNoteEntries(int year, YearlyNotePanel panel) {
    return entriesByYear.getOrDefault(year, Map.of()).getOrDefault(panel, List.of());
  }

  @Override
  public void addNoteEntry(int year, YearlyNotePanel panel, String text) {
    Map<YearlyNotePanel, List<String>> panels =
        entriesByYear.computeIfAbsent(year, key -> new EnumMap<>(YearlyNotePanel.class));
    List<String> updated = new ArrayList<>(panels.getOrDefault(panel, List.of()));
    updated.add(text);
    panels.put(panel, updated);
  }
}
