package com.projecttheme.yearly.application.port.out;

public interface YearlyVisionBoardRepository {

  String getLifeVision(int year);

  void setLifeVision(int year, String text);

  String getYearlyGoals(int year);

  void setYearlyGoals(int year, String text);

  String getFocusNeeded(int year);

  void setFocusNeeded(int year, String text);

  String getChangesNeeded(int year);

  void setChangesNeeded(int year, String text);

  String getReading(int year);

  void setReading(int year, String text);
}
