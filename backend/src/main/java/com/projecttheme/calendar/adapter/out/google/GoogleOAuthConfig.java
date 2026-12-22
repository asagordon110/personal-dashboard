package com.projecttheme.calendar.adapter.out.google;

import com.google.api.client.auth.oauth2.AuthorizationCodeFlow;
import com.google.api.client.auth.oauth2.BearerToken;
import com.google.api.client.auth.oauth2.ClientParametersAuthentication;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.client.util.store.FileDataStoreFactory;
import java.io.File;
import java.io.IOException;
import java.util.List;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableConfigurationProperties(GoogleCalendarProperties.class)
public class GoogleOAuthConfig {

  @Bean
  HttpTransport googleHttpTransport() {
    return new NetHttpTransport();
  }

  @Bean
  JsonFactory googleJsonFactory() {
    return GsonFactory.getDefaultInstance();
  }

  @Bean
  AuthorizationCodeFlow authorizationCodeFlow(GoogleCalendarProperties properties)
      throws IOException {
    return buildFlow(properties);
  }

  @Bean
  GoogleOAuthService googleOAuthService(
      AuthorizationCodeFlow flow, GoogleCalendarProperties properties) {
    return new GoogleOAuthService(flow, properties);
  }

  /** Package-visible so tests can build a flow pointed at WireMock without a Spring context. */
  static AuthorizationCodeFlow buildFlow(GoogleCalendarProperties properties) throws IOException {
    File tokenStoreDirectory = new File(properties.tokenStoreDirectory());
    return new AuthorizationCodeFlow.Builder(
            BearerToken.authorizationHeaderAccessMethod(),
            new NetHttpTransport(),
            GsonFactory.getDefaultInstance(),
            new GenericUrl(properties.tokenServerUrl()),
            new ClientParametersAuthentication(properties.clientId(), properties.clientSecret()),
            properties.clientId(),
            properties.authorizationServerUrl())
        .setScopes(List.of(properties.scope()))
        .setDataStoreFactory(new FileDataStoreFactory(tokenStoreDirectory))
        .build();
  }
}
