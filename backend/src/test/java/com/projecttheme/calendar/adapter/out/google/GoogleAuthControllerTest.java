package com.projecttheme.calendar.adapter.out.google;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.assertj.MockMvcTester.create;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(GoogleAuthController.class)
class GoogleAuthControllerTest {

  @Autowired private MockMvc mockMvc;

  @MockitoBean private GoogleOAuthService googleOAuthService;

  @Test
  void redirectsToTheGoogleConsentScreen() {
    given(googleOAuthService.buildAuthorizationUrl())
        .willReturn("https://accounts.google.com/o/oauth2/v2/auth?client_id=abc");

    create(mockMvc)
        .get()
        .uri("/calendar/google/authorize")
        .assertThat()
        .hasStatus3xxRedirection()
        .hasRedirectedUrl("https://accounts.google.com/o/oauth2/v2/auth?client_id=abc");
  }

  @Test
  void exchangesTheCodeOnCallbackAndConfirms() {
    create(mockMvc)
        .get()
        .uri("/calendar/google/oauth2callback?code=test-code")
        .assertThat()
        .hasStatusOk()
        .bodyText()
        .contains("Connected");
  }
}
