package com.projecttheme.shared.google;

import java.net.URI;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * The one-time Google connect flow, shared by every feature that reads Google data (Calendar,
 * Gmail). Opened by hand in a browser, not called by the SPA.
 */
@RestController
@RequestMapping("/google")
public class GoogleAuthController {

  private final GoogleOAuthService googleOAuthService;

  public GoogleAuthController(GoogleOAuthService googleOAuthService) {
    this.googleOAuthService = googleOAuthService;
  }

  @GetMapping("/authorize")
  public ResponseEntity<Void> authorize() {
    return ResponseEntity.status(302)
        .location(URI.create(googleOAuthService.buildAuthorizationUrl()))
        .build();
  }

  @GetMapping(value = "/oauth2callback", produces = MediaType.TEXT_PLAIN_VALUE)
  public String oauth2Callback(@RequestParam String code) {
    googleOAuthService.exchangeAuthorizationCode(code);
    return "Connected! You can close this tab.";
  }
}
