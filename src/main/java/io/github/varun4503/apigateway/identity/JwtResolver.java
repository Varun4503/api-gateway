package io.github.varun4503.apigateway.identity;

import java.util.Optional;

import io.github.varun4503.apigateway.context.Identity;
import io.github.varun4503.apigateway.context.enums.IdentityType;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.annotation.Order;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class JwtResolver implements IdentityResolver{
	
	@Override
	public Optional<Identity> resolve(HttpServletRequest request) {
		
		Authentication auth=
				SecurityContextHolder
						.getContext()
						.getAuthentication();
		
		// NOTE:
		// Spring Security may populate the SecurityContext with an
		// AnonymousAuthenticationToken when anonymous access is enabled.
		// In such cases, auth.isAuthenticated() may still return true.
		//
		// Example:
		// auth.getName() -> "anonymousUser"
		// So in the future we may need an additional check to distinguish
		// authenticated users from anonymous users, otherwise this resolver
		// could incorrectly return:
		//
		// Identity(USER, "anonymousUser")
		//
		// instead of letting AnonymousResolver handle the request.
		
		if(auth==null || !auth.isAuthenticated()){
			return Optional.empty();
		}
		
		return Optional.of(
				new Identity(
						IdentityType.USER,
						auth.getName()
				)
		);
	}
}
