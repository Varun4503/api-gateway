package io.github.varun4503.apigateway.context;

import java.util.Objects;

import io.github.varun4503.apigateway.context.enums.IdentityType;

public record Identity(
		IdentityType type,
		String id
) {
	public Identity{
		Objects.requireNonNull(type, "Identity type cannot be null");
		
		if(id==null || id.isBlank())
			throw new IllegalArgumentException("Id cannot be blank or null");
	}
}
