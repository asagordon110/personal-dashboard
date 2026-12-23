package com.projecttheme.quarterly.adapter.in.web;

import com.projecttheme.quarterly.application.port.in.AddQuarterlyImprovementEntry;
import com.projecttheme.quarterly.application.port.in.AddQuarterlyReadingEntry;
import com.projecttheme.quarterly.application.port.in.AddQuarterlyWin;
import com.projecttheme.quarterly.application.port.in.GetQuarterlyReview;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/quarterly", produces = MediaType.APPLICATION_JSON_VALUE)
public class QuarterlyController {

  private final GetQuarterlyReview getQuarterlyReview;
  private final AddQuarterlyReadingEntry addQuarterlyReadingEntry;
  private final AddQuarterlyImprovementEntry addQuarterlyImprovementEntry;
  private final AddQuarterlyWin addQuarterlyWin;

  public QuarterlyController(
      GetQuarterlyReview getQuarterlyReview,
      AddQuarterlyReadingEntry addQuarterlyReadingEntry,
      AddQuarterlyImprovementEntry addQuarterlyImprovementEntry,
      AddQuarterlyWin addQuarterlyWin) {
    this.getQuarterlyReview = getQuarterlyReview;
    this.addQuarterlyReadingEntry = addQuarterlyReadingEntry;
    this.addQuarterlyImprovementEntry = addQuarterlyImprovementEntry;
    this.addQuarterlyWin = addQuarterlyWin;
  }

  @GetMapping
  public QuarterlyReviewResponse getQuarterlyReview() {
    return QuarterlyReviewResponse.from(getQuarterlyReview.getQuarterlyReview());
  }

  @PostMapping("/reading-entries")
  public QuarterlyReviewResponse addReadingEntry(@Valid @RequestBody QuarterlyTextRequest request) {
    return QuarterlyReviewResponse.from(
        addQuarterlyReadingEntry.addQuarterlyReadingEntry(request.text()));
  }

  @PostMapping("/improvement-entries")
  public QuarterlyReviewResponse addImprovementEntry(
      @Valid @RequestBody QuarterlyTextRequest request) {
    return QuarterlyReviewResponse.from(
        addQuarterlyImprovementEntry.addQuarterlyImprovementEntry(request.text()));
  }

  @PostMapping("/wins")
  public QuarterlyReviewResponse addQuarterlyWin(@Valid @RequestBody QuarterlyTextRequest request) {
    return QuarterlyReviewResponse.from(addQuarterlyWin.addQuarterlyWin(request.text()));
  }
}
