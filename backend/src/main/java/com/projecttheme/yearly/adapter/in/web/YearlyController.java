package com.projecttheme.yearly.adapter.in.web;

import com.projecttheme.yearly.application.port.in.AddChangesNeededEntry;
import com.projecttheme.yearly.application.port.in.AddFocusBucket;
import com.projecttheme.yearly.application.port.in.AddFocusNeededEntry;
import com.projecttheme.yearly.application.port.in.AddLifeVisionEntry;
import com.projecttheme.yearly.application.port.in.AddYearlyGoalEntry;
import com.projecttheme.yearly.application.port.in.AddYearlyReadingEntry;
import com.projecttheme.yearly.application.port.in.AddYearlyWin;
import com.projecttheme.yearly.application.port.in.GetYearlyVisionBoard;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/yearly", produces = MediaType.APPLICATION_JSON_VALUE)
public class YearlyController {

  private final GetYearlyVisionBoard getYearlyVisionBoard;
  private final AddLifeVisionEntry addLifeVisionEntry;
  private final AddYearlyGoalEntry addYearlyGoalEntry;
  private final AddFocusNeededEntry addFocusNeededEntry;
  private final AddChangesNeededEntry addChangesNeededEntry;
  private final AddYearlyReadingEntry addYearlyReadingEntry;
  private final AddYearlyWin addYearlyWin;
  private final AddFocusBucket addFocusBucket;

  public YearlyController(
      GetYearlyVisionBoard getYearlyVisionBoard,
      AddLifeVisionEntry addLifeVisionEntry,
      AddYearlyGoalEntry addYearlyGoalEntry,
      AddFocusNeededEntry addFocusNeededEntry,
      AddChangesNeededEntry addChangesNeededEntry,
      AddYearlyReadingEntry addYearlyReadingEntry,
      AddYearlyWin addYearlyWin,
      AddFocusBucket addFocusBucket) {
    this.getYearlyVisionBoard = getYearlyVisionBoard;
    this.addLifeVisionEntry = addLifeVisionEntry;
    this.addYearlyGoalEntry = addYearlyGoalEntry;
    this.addFocusNeededEntry = addFocusNeededEntry;
    this.addChangesNeededEntry = addChangesNeededEntry;
    this.addYearlyReadingEntry = addYearlyReadingEntry;
    this.addYearlyWin = addYearlyWin;
    this.addFocusBucket = addFocusBucket;
  }

  @GetMapping
  public YearlyVisionBoardResponse getYearlyVisionBoard() {
    return YearlyVisionBoardResponse.from(getYearlyVisionBoard.getYearlyVisionBoard());
  }

  @PostMapping("/life-vision-entries")
  public YearlyVisionBoardResponse addLifeVisionEntry(
      @Valid @RequestBody YearlyTextRequest request) {
    return YearlyVisionBoardResponse.from(addLifeVisionEntry.addLifeVisionEntry(request.text()));
  }

  @PostMapping("/yearly-goal-entries")
  public YearlyVisionBoardResponse addYearlyGoalEntry(
      @Valid @RequestBody YearlyTextRequest request) {
    return YearlyVisionBoardResponse.from(addYearlyGoalEntry.addYearlyGoalEntry(request.text()));
  }

  @PostMapping("/focus-needed-entries")
  public YearlyVisionBoardResponse addFocusNeededEntry(
      @Valid @RequestBody YearlyTextRequest request) {
    return YearlyVisionBoardResponse.from(addFocusNeededEntry.addFocusNeededEntry(request.text()));
  }

  @PostMapping("/changes-needed-entries")
  public YearlyVisionBoardResponse addChangesNeededEntry(
      @Valid @RequestBody YearlyTextRequest request) {
    return YearlyVisionBoardResponse.from(
        addChangesNeededEntry.addChangesNeededEntry(request.text()));
  }

  @PostMapping("/reading-entries")
  public YearlyVisionBoardResponse addYearlyReadingEntry(
      @Valid @RequestBody YearlyTextRequest request) {
    return YearlyVisionBoardResponse.from(
        addYearlyReadingEntry.addYearlyReadingEntry(request.text()));
  }

  @PostMapping("/wins")
  public YearlyVisionBoardResponse addYearlyWin(@Valid @RequestBody YearlyTextRequest request) {
    return YearlyVisionBoardResponse.from(addYearlyWin.addYearlyWin(request.text()));
  }

  @PostMapping("/focus-buckets")
  public YearlyVisionBoardResponse addYearlyFocusBucket(
      @Valid @RequestBody AddFocusBucketRequest request) {
    return YearlyVisionBoardResponse.from(
        addFocusBucket.addFocusBucket(request.title(), request.information()));
  }
}
