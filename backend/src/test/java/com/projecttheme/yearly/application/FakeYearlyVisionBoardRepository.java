package com.projecttheme.yearly.application;

import com.projecttheme.yearly.application.port.out.YearlyVisionBoardRepository;
import java.util.HashMap;
import java.util.Map;

class FakeYearlyVisionBoardRepository implements YearlyVisionBoardRepository {

  private final Map<Integer, String> lifeVision = new HashMap<>();
  private final Map<Integer, String> yearlyGoals = new HashMap<>();
  private final Map<Integer, String> focusNeeded = new HashMap<>();
  private final Map<Integer, String> changesNeeded = new HashMap<>();
  private final Map<Integer, String> reading = new HashMap<>();

  @Override
  public String getLifeVision(int year) {
    return lifeVision.getOrDefault(year, "");
  }

  @Override
  public void setLifeVision(int year, String text) {
    lifeVision.put(year, text);
  }

  @Override
  public String getYearlyGoals(int year) {
    return yearlyGoals.getOrDefault(year, "");
  }

  @Override
  public void setYearlyGoals(int year, String text) {
    yearlyGoals.put(year, text);
  }

  @Override
  public String getFocusNeeded(int year) {
    return focusNeeded.getOrDefault(year, "");
  }

  @Override
  public void setFocusNeeded(int year, String text) {
    focusNeeded.put(year, text);
  }

  @Override
  public String getChangesNeeded(int year) {
    return changesNeeded.getOrDefault(year, "");
  }

  @Override
  public void setChangesNeeded(int year, String text) {
    changesNeeded.put(year, text);
  }

  @Override
  public String getReading(int year) {
    return reading.getOrDefault(year, "");
  }

  @Override
  public void setReading(int year, String text) {
    reading.put(year, text);
  }
}
