package com.projecttheme.money.adapter.in.web;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.assertj.MockMvcTester.create;

import com.projecttheme.money.application.port.in.AddFixedCost;
import com.projecttheme.money.application.port.in.GetMoneyStatus;
import com.projecttheme.money.application.port.in.UpdateGroceryCost;
import com.projecttheme.money.application.port.in.UpdateSavingsBalance;
import com.projecttheme.money.domain.MoneyStatus;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(MoneyController.class)
class MoneyControllerTest {

  @Autowired private MockMvc mockMvc;

  @MockitoBean private GetMoneyStatus getMoneyStatus;

  @MockitoBean private UpdateSavingsBalance updateSavingsBalance;

  @MockitoBean private UpdateGroceryCost updateGroceryCost;

  @MockitoBean private AddFixedCost addFixedCost;

  private static MoneyStatus aStatus(BigDecimal savings) {
    return new MoneyStatus(
        savings, new BigDecimal("10000.00"), BigDecimal.valueOf(450), List.of(), BigDecimal.ZERO);
  }

  @Test
  void returnsMoneyStatusWithComputedProgress() {
    given(getMoneyStatus.getMoneyStatus()).willReturn(aStatus(BigDecimal.valueOf(2500)));

    create(mockMvc)
        .get()
        .uri("/money")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.savingsProgressPercent")
        .isEqualTo(25);
  }

  @Test
  void capsProgressAtOneHundredWhenBalanceExceedsTheTarget() {
    given(getMoneyStatus.getMoneyStatus()).willReturn(aStatus(BigDecimal.valueOf(15000)));

    create(mockMvc)
        .get()
        .uri("/money")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.savingsProgressPercent")
        .isEqualTo(100);
  }

  @Test
  void updatesSavingsBalance() {
    given(updateSavingsBalance.updateSavingsBalance(BigDecimal.valueOf(3000)))
        .willReturn(aStatus(BigDecimal.valueOf(3000)));

    create(mockMvc)
        .patch()
        .uri("/money/savings-balance")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"currentSavingsBalance\":3000}")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.currentSavingsBalance")
        .isEqualTo(3000);
  }

  @Test
  void rejectsANegativeSavingsBalance() {
    create(mockMvc)
        .patch()
        .uri("/money/savings-balance")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"currentSavingsBalance\":-1}")
        .assertThat()
        .hasStatus(HttpStatus.BAD_REQUEST);
  }

  @Test
  void updatesGroceryCost() {
    given(updateGroceryCost.updateGroceryCost(BigDecimal.valueOf(500)))
        .willReturn(aStatus(BigDecimal.ZERO));

    create(mockMvc)
        .patch()
        .uri("/money/grocery-cost")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"monthlyGroceryCost\":500}")
        .assertThat()
        .hasStatusOk();
  }

  @Test
  void addsAFixedCost() {
    given(addFixedCost.addFixedCost(eq("Rent"), any(), any())).willReturn(aStatus(BigDecimal.ZERO));

    create(mockMvc)
        .post()
        .uri("/money/fixed-costs")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"name\":\"Rent\",\"monthlyAmount\":1301}")
        .assertThat()
        .hasStatusOk();
  }

  @Test
  void rejectsABlankFixedCostName() {
    create(mockMvc)
        .post()
        .uri("/money/fixed-costs")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"name\":\"\",\"monthlyAmount\":50}")
        .assertThat()
        .hasStatus(HttpStatus.BAD_REQUEST);
  }
}
