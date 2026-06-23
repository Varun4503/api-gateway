package io.github.varun4503.apigateway.identity;

import java.util.Optional;

import io.github.varun4503.apigateway.context.Identity;
import jakarta.servlet.http.HttpServletRequest;

public interface IdentityResolver {
	Optional<Identity> resolve(HttpServletRequest request);
}
