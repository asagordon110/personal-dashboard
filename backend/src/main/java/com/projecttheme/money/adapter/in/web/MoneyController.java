package com.projecttheme.money.adapter.in.web;

import com.projecttheme.money.application.port.in.AddFixedCost;
import com.projecttheme.money.application.port.in.GetMoneyStatus;
import com.projecttheme.money.application.port.in.UpdateGroceryCost;
import com.projecttheme.money.application.port.in.UpdateSavingsBalance;
import jakarta.validation.Valid;
import java.util.Optional;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/money", produces = MediaType.APPLICATION_JSON_VALUE)
public class MoneyController {

  private final GetMoneyStatus getMoneyStatus;
  private final UpdateSavingsBalance updateSavingsBalance;
  private final UpdateGroceryCost updateGroceryCost;
  private final AddFixedCost addFixedCost;

  public MoneyController(
      GetMoneyStatus getMoneyStatus,
      UpdateSavingsBalance updateSavingsBalance,
      UpdateGroceryCost updateGroceryCost,
      AddFixedCost addFixedCost) {
    this.getMoneyStatus = getMoneyStatus;
    this.updateSavingsBalance = updateSavingsBalance;
    this.updateGroceryCost = updateGroceryCost;
    this.addFixedCost = addFixedCost;
  }

  @GetMapping
  public MoneyStatusResponse status() {
    return MoneyStatusResponse.from(getMoneyStatus.getMoneyStatus());
  }

  @PatchMapping("/savings-balance")
  public MoneyStatusResponse updateSavingsBalance(
      @Valid @RequestBody UpdateSavingsBalanceRequest request) {
    return MoneyStatusResponse.from(
        updateSavingsBalance.updateSavingsBalance(request.currentSavingsBalance()));
  }

  @PatchMapping("/grocery-cost")
  public MoneyStatusResponse updateGroceryCost(
      @Valid @RequestBody UpdateGroceryCostRequest request) {
    return MoneyStatusResponse.from(
        updateGroceryCost.updateGroceryCost(request.monthlyGroceryCost()));
  }

  @PostMapping("/fixed-costs")
  public MoneyStatusResponse addFixedCost(@Valid @RequestBody AddFixedCostRequest request) {
    return MoneyStatusResponse.from(
        addFixedCost.addFixedCost(
            request.name(), request.monthlyAmount(), Optional.ofNullable(request.endDate())));
  }
}
