package com.projecttheme.yearly.adapter.in.web;

import com.projecttheme.yearly.domain.YearlyVisionBoard;
import java.util.List;

public record YearlyVisionBoardResponse(
    int year,
    String lifeVision,
    String yearlyGoals,
    String focusNeeded,
    String changesNeeded,
    String reading,
    List<String> wins,
    List<FocusBucketResponse> focusBuckets) {

  public static YearlyVisionBoardResponse from(YearlyVisionBoard board) {
    return new YearlyVisionBoardResponse(
        board.year(),
        board.lifeVision(),
        board.yearlyGoals(),
        board.focusNeeded(),
        board.changesNeeded(),
        board.reading(),
        board.wins(),
        board.focusBuckets().stream().map(FocusBucketResponse::from).toList());
  }
}
