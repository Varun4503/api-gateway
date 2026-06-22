package io.github.varun4503.apigateway.context;

public record RequestContext(
		String ipAddress,
		String routePath,
		String method
) {

}
