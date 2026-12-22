package com.projecttheme.weekly.adapter.in.web;

import com.projecttheme.weekly.application.port.in.AddWeeklyWin;
import com.projecttheme.weekly.application.port.in.GetWeeklyReview;
import com.projecttheme.weekly.application.port.in.UpdateWeeklyMainFocus;
import com.projecttheme.weekly.application.port.in.UpdateWeeklyReading;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/weekly", produces = MediaType.APPLICATION_JSON_VALUE)
public class WeeklyReviewController {

  private final GetWeeklyReview getWeeklyReview;
  private final UpdateWeeklyMainFocus updateWeeklyMainFocus;
  private final UpdateWeeklyReading updateWeeklyReading;
  private final AddWeeklyWin addWeeklyWin;

  public WeeklyReviewController(
      GetWeeklyReview getWeeklyReview,
      UpdateWeeklyMainFocus updateWeeklyMainFocus,
      UpdateWeeklyReading updateWeeklyReading,
      AddWeeklyWin addWeeklyWin) {
    this.getWeeklyReview = getWeeklyReview;
    this.updateWeeklyMainFocus = updateWeeklyMainFocus;
    this.updateWeeklyReading = updateWeeklyReading;
    this.addWeeklyWin = addWeeklyWin;
  }

  @GetMapping
  public WeeklyReviewResponse getWeeklyReview() {
    return WeeklyReviewResponse.from(getWeeklyReview.getWeeklyReview());
  }

  @PatchMapping("/main-focus")
  public WeeklyReviewResponse updateWeeklyMainFocus(@Valid @RequestBody WeeklyTextRequest request) {
    return WeeklyReviewResponse.from(updateWeeklyMainFocus.updateWeeklyMainFocus(request.text()));
  }

  @PatchMapping("/reading")
  public WeeklyReviewResponse updateWeeklyReading(@Valid @RequestBody WeeklyTextRequest request) {
    return WeeklyReviewResponse.from(updateWeeklyReading.updateWeeklyReading(request.text()));
  }

  @PostMapping("/wins")
  public WeeklyReviewResponse addWeeklyWin(@Valid @RequestBody WeeklyTextRequest request) {
    return WeeklyReviewResponse.from(addWeeklyWin.addWeeklyWin(request.text()));
  }
}
