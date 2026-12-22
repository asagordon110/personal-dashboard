package com.projecttheme.yearly.application;

import com.projecttheme.yearly.application.port.out.YearlyWinRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

class FakeYearlyWinRepository implements YearlyWinRepository {

  private final Map<Integer, List<String>> winsByYear = new ConcurrentHashMap<>();

  @Override
  public List<String> findAllForYear(int year) {
    return winsByYear.getOrDefault(year, List.of());
  }

  @Override
  public void add(int year, String text) {
    winsByYear.computeIfAbsent(year, key -> new ArrayList<>()).add(text);
  }
}
