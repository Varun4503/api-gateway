package io.github.varun4503.apigateway.identity;

import java.util.List;
import java.util.Optional;

import io.github.varun4503.apigateway.context.Identity;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class IdentityResolutionService {
	
	private final List<IdentityResolver> resolverList;
	
	public Identity resolveIdentity(HttpServletRequest request){
		
		for(IdentityResolver resolver : resolverList){
			
			Optional<Identity> identity= resolver.resolve(request);
			
			if(identity.isPresent()) return identity.get();
		}
		
		throw new IllegalStateException("No identity could be resolved");
	}
	
}
