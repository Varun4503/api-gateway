package io.github.varun4503.apigateway.context;

public record RateLimitContext(
		String ipAddress,
		String userId,
		String routePath
) {}
