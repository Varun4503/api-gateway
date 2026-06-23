package io.github.varun4503.apigateway.ratelimit;

import io.github.varun4503.apigateway.context.RateLimitContext;

public interface RateLimiter {
	
	boolean isAllowed(RateLimitContext context);
}
