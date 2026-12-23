package com.projecttheme.weekly.adapter.in.web;

import com.projecttheme.weekly.application.port.in.AddWeeklyFocusEntry;
import com.projecttheme.weekly.application.port.in.AddWeeklyReadingEntry;
import com.projecttheme.weekly.application.port.in.AddWeeklyTodoEntry;
import com.projecttheme.weekly.application.port.in.AddWeeklyWin;
import com.projecttheme.weekly.application.port.in.GetWeeklyReview;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/weekly", produces = MediaType.APPLICATION_JSON_VALUE)
public class WeeklyReviewController {

  private final GetWeeklyReview getWeeklyReview;
  private final AddWeeklyFocusEntry addWeeklyFocusEntry;
  private final AddWeeklyReadingEntry addWeeklyReadingEntry;
  private final AddWeeklyTodoEntry addWeeklyTodoEntry;
  private final AddWeeklyWin addWeeklyWin;

  public WeeklyReviewController(
      GetWeeklyReview getWeeklyReview,
      AddWeeklyFocusEntry addWeeklyFocusEntry,
      AddWeeklyReadingEntry addWeeklyReadingEntry,
      AddWeeklyTodoEntry addWeeklyTodoEntry,
      AddWeeklyWin addWeeklyWin) {
    this.getWeeklyReview = getWeeklyReview;
    this.addWeeklyFocusEntry = addWeeklyFocusEntry;
    this.addWeeklyReadingEntry = addWeeklyReadingEntry;
    this.addWeeklyTodoEntry = addWeeklyTodoEntry;
    this.addWeeklyWin = addWeeklyWin;
  }

  @GetMapping
  public WeeklyReviewResponse getWeeklyReview() {
    return WeeklyReviewResponse.from(getWeeklyReview.getWeeklyReview());
  }

  @PostMapping("/focus-entries")
  public WeeklyReviewResponse addFocusEntry(@Valid @RequestBody WeeklyTextRequest request) {
    return WeeklyReviewResponse.from(addWeeklyFocusEntry.addWeeklyFocusEntry(request.text()));
  }

  @PostMapping("/reading-entries")
  public WeeklyReviewResponse addReadingEntry(@Valid @RequestBody WeeklyTextRequest request) {
    return WeeklyReviewResponse.from(addWeeklyReadingEntry.addWeeklyReadingEntry(request.text()));
  }

  @PostMapping("/todo-entries")
  public WeeklyReviewResponse addTodoEntry(@Valid @RequestBody WeeklyTextRequest request) {
    return WeeklyReviewResponse.from(addWeeklyTodoEntry.addWeeklyTodoEntry(request.text()));
  }

  @PostMapping("/wins")
  public WeeklyReviewResponse addWeeklyWin(@Valid @RequestBody WeeklyTextRequest request) {
    return WeeklyReviewResponse.from(addWeeklyWin.addWeeklyWin(request.text()));
  }
}
