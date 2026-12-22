package com.projecttheme.calendar.adapter.out.google;

import com.google.api.client.auth.oauth2.AuthorizationCodeFlow;
import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.auth.oauth2.TokenResponse;
import java.io.IOException;
import java.io.UncheckedIOException;

/** A single-owner app only ever has one Google identity, so this is the fixed credential key. */
public class GoogleOAuthService {

  private static final String OWNER_USER_ID = "owner";

  private final AuthorizationCodeFlow flow;
  private final GoogleCalendarProperties properties;

  public GoogleOAuthService(AuthorizationCodeFlow flow, GoogleCalendarProperties properties) {
    this.flow = flow;
    this.properties = properties;
  }

  public String buildAuthorizationUrl() {
    return flow.newAuthorizationUrl().setRedirectUri(properties.redirectUri()).build();
  }

  public void exchangeAuthorizationCode(String code) {
    try {
      TokenResponse tokenResponse =
          flow.newTokenRequest(code).setRedirectUri(properties.redirectUri()).execute();
      flow.createAndStoreCredential(tokenResponse, OWNER_USER_ID);
    } catch (IOException e) {
      throw new UncheckedIOException(e);
    }
  }

  public boolean hasStoredCredentials() {
    return loadCredential() != null;
  }

  public Credential loadCredential() {
    try {
      return flow.loadCredential(OWNER_USER_ID);
    } catch (IOException e) {
      throw new UncheckedIOException(e);
    }
  }
}
