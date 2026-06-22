package io.github.varun4503.apigateway.identity;

import java.util.Optional;

import io.github.varun4503.apigateway.context.Identity;
import io.github.varun4503.apigateway.context.enums.IdentityType;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(999)
public class AnonymousResolver implements IdentityResolver{
	
	@Override
	public Optional<Identity> resolve(HttpServletRequest request) {
		return Optional.of(
				new Identity(
						IdentityType.ANONYMOUS,
						request.getRemoteAddr()
				)
		);
	}
}
