package com.projecttheme.shared.google;

import java.util.List;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Non-secret URLs default to real Google endpoints (application.yml); tests override them to point
 * at WireMock instead, so nothing here ever calls Google for real outside manual verification. One
 * owner, one Google identity, one token covering every scope this app needs (Calendar and Gmail
 * read access) - shared across features rather than reconnecting per feature.
 */
@ConfigurationProperties(prefix = "projecttheme.google")
public record GoogleOAuthProperties(
    String clientId,
    String clientSecret,
    String authorizationServerUrl,
    String tokenServerUrl,
    List<String> scopes,
    String tokenStoreDirectory,
    String redirectUri) {}
