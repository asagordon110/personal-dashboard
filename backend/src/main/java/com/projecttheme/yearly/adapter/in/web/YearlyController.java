package com.projecttheme.yearly.adapter.in.web;

import com.projecttheme.yearly.application.port.in.AddFocusBucket;
import com.projecttheme.yearly.application.port.in.AddYearlyWin;
import com.projecttheme.yearly.application.port.in.GetYearlyVisionBoard;
import com.projecttheme.yearly.application.port.in.UpdateChangesNeeded;
import com.projecttheme.yearly.application.port.in.UpdateFocusNeeded;
import com.projecttheme.yearly.application.port.in.UpdateLifeVision;
import com.projecttheme.yearly.application.port.in.UpdateYearlyGoals;
import com.projecttheme.yearly.application.port.in.UpdateYearlyReading;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/yearly", produces = MediaType.APPLICATION_JSON_VALUE)
public class YearlyController {

  private final GetYearlyVisionBoard getYearlyVisionBoard;
  private final UpdateLifeVision updateLifeVision;
  private final UpdateYearlyGoals updateYearlyGoals;
  private final UpdateFocusNeeded updateFocusNeeded;
  private final UpdateChangesNeeded updateChangesNeeded;
  private final UpdateYearlyReading updateYearlyReading;
  private final AddYearlyWin addYearlyWin;
  private final AddFocusBucket addFocusBucket;

  public YearlyController(
      GetYearlyVisionBoard getYearlyVisionBoard,
      UpdateLifeVision updateLifeVision,
      UpdateYearlyGoals updateYearlyGoals,
      UpdateFocusNeeded updateFocusNeeded,
      UpdateChangesNeeded updateChangesNeeded,
      UpdateYearlyReading updateYearlyReading,
      AddYearlyWin addYearlyWin,
      AddFocusBucket addFocusBucket) {
    this.getYearlyVisionBoard = getYearlyVisionBoard;
    this.updateLifeVision = updateLifeVision;
    this.updateYearlyGoals = updateYearlyGoals;
    this.updateFocusNeeded = updateFocusNeeded;
    this.updateChangesNeeded = updateChangesNeeded;
    this.updateYearlyReading = updateYearlyReading;
    this.addYearlyWin = addYearlyWin;
    this.addFocusBucket = addFocusBucket;
  }

  @GetMapping
  public YearlyVisionBoardResponse getYearlyVisionBoard() {
    return YearlyVisionBoardResponse.from(getYearlyVisionBoard.getYearlyVisionBoard());
  }

  @PatchMapping("/life-vision")
  public YearlyVisionBoardResponse updateYearlyLifeVision(
      @Valid @RequestBody UpdateTextRequest request) {
    return YearlyVisionBoardResponse.from(updateLifeVision.updateLifeVision(request.text()));
  }

  @PatchMapping("/yearly-goals")
  public YearlyVisionBoardResponse updateYearlyGoals(
      @Valid @RequestBody UpdateTextRequest request) {
    return YearlyVisionBoardResponse.from(updateYearlyGoals.updateYearlyGoals(request.text()));
  }

  @PatchMapping("/focus-needed")
  public YearlyVisionBoardResponse updateYearlyFocusNeeded(
      @Valid @RequestBody UpdateTextRequest request) {
    return YearlyVisionBoardResponse.from(updateFocusNeeded.updateFocusNeeded(request.text()));
  }

  @PatchMapping("/changes-needed")
  public YearlyVisionBoardResponse updateYearlyChangesNeeded(
      @Valid @RequestBody UpdateTextRequest request) {
    return YearlyVisionBoardResponse.from(updateChangesNeeded.updateChangesNeeded(request.text()));
  }

  @PatchMapping("/reading")
  public YearlyVisionBoardResponse updateYearlyReading(
      @Valid @RequestBody UpdateTextRequest request) {
    return YearlyVisionBoardResponse.from(updateYearlyReading.updateYearlyReading(request.text()));
  }

  @PostMapping("/wins")
  public YearlyVisionBoardResponse addYearlyWin(@Valid @RequestBody AddWinRequest request) {
    return YearlyVisionBoardResponse.from(addYearlyWin.addYearlyWin(request.text()));
  }

  @PostMapping("/focus-buckets")
  public YearlyVisionBoardResponse addYearlyFocusBucket(
      @Valid @RequestBody AddFocusBucketRequest request) {
    return YearlyVisionBoardResponse.from(
        addFocusBucket.addFocusBucket(request.title(), request.information()));
  }
}
