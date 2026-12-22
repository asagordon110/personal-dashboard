package com.projecttheme.yearly.application.port.out;

import java.util.List;

public interface YearlyWinRepository {

  List<String> findAllForYear(int year);

  void add(int year, String text);
}
