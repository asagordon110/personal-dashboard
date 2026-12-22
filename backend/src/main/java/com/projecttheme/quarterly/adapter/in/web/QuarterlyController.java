package com.projecttheme.quarterly.adapter.in.web;

import com.projecttheme.quarterly.application.port.in.AddQuarterlyWin;
import com.projecttheme.quarterly.application.port.in.GetQuarterlyReview;
import com.projecttheme.quarterly.application.port.in.UpdateQuarterlyReading;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/quarterly", produces = MediaType.APPLICATION_JSON_VALUE)
public class QuarterlyController {

  private final GetQuarterlyReview getQuarterlyReview;
  private final UpdateQuarterlyReading updateQuarterlyReading;
  private final AddQuarterlyWin addQuarterlyWin;

  public QuarterlyController(
      GetQuarterlyReview getQuarterlyReview,
      UpdateQuarterlyReading updateQuarterlyReading,
      AddQuarterlyWin addQuarterlyWin) {
    this.getQuarterlyReview = getQuarterlyReview;
    this.updateQuarterlyReading = updateQuarterlyReading;
    this.addQuarterlyWin = addQuarterlyWin;
  }

  @GetMapping
  public QuarterlyReviewResponse getQuarterlyReview() {
    return QuarterlyReviewResponse.from(getQuarterlyReview.getQuarterlyReview());
  }

  @PatchMapping("/reading")
  public QuarterlyReviewResponse updateQuarterlyReading(
      @Valid @RequestBody UpdateQuarterlyReadingRequest request) {
    return QuarterlyReviewResponse.from(
        updateQuarterlyReading.updateQuarterlyReading(request.text()));
  }

  @PostMapping("/wins")
  public QuarterlyReviewResponse addQuarterlyWin(
      @Valid @RequestBody AddQuarterlyWinRequest request) {
    return QuarterlyReviewResponse.from(addQuarterlyWin.addQuarterlyWin(request.text()));
  }
}
