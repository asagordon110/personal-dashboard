package com.projecttheme.nutrition.adapter.in.web;

import com.projecttheme.nutrition.application.port.in.GetNutritionTargets;
import com.projecttheme.nutrition.application.port.in.GetWeightLog;
import com.projecttheme.nutrition.application.port.in.LogWeightEntry;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/nutrition", produces = MediaType.APPLICATION_JSON_VALUE)
public class NutritionController {

  private final GetNutritionTargets getNutritionTargets;
  private final GetWeightLog getWeightLog;
  private final LogWeightEntry logWeightEntry;

  public NutritionController(
      GetNutritionTargets getNutritionTargets,
      GetWeightLog getWeightLog,
      LogWeightEntry logWeightEntry) {
    this.getNutritionTargets = getNutritionTargets;
    this.getWeightLog = getWeightLog;
    this.logWeightEntry = logWeightEntry;
  }

  @GetMapping("/targets")
  public NutritionTargetsResponse targets() {
    return NutritionTargetsResponse.from(getNutritionTargets.getNutritionTargets());
  }

  @GetMapping("/weight-log")
  public WeightLogResponse weightLog() {
    return WeightLogResponse.from(getWeightLog.getWeightLog());
  }

  @PostMapping("/weight-log")
  public WeightEntryResponse logWeight(@Valid @RequestBody LogWeightEntryRequest request) {
    return WeightEntryResponse.from(
        logWeightEntry.logWeightEntry(request.date(), request.weightLb()));
  }
}
