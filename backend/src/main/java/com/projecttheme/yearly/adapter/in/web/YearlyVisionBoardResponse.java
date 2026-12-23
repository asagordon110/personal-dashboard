package com.projecttheme.yearly.adapter.in.web;

import com.projecttheme.goals.adapter.in.web.GoalResponse;
import com.projecttheme.yearly.domain.YearlyVisionBoard;
import java.util.List;

public record YearlyVisionBoardResponse(
    int year,
    List<String> lifeVisionEntries,
    List<String> yearlyGoalEntries,
    List<String> focusNeededEntries,
    List<String> changesNeededEntries,
    List<String> readingEntries,
    List<String> wins,
    List<FocusBucketResponse> focusBuckets,
    List<GoalResponse> goals) {

  public static YearlyVisionBoardResponse from(YearlyVisionBoard board) {
    return new YearlyVisionBoardResponse(
        board.year(),
        board.lifeVisionEntries(),
        board.yearlyGoalEntries(),
        board.focusNeededEntries(),
        board.changesNeededEntries(),
        board.readingEntries(),
        board.wins(),
        board.focusBuckets().stream().map(FocusBucketResponse::from).toList(),
        board.goals().stream().map(GoalResponse::from).toList());
  }
}
