package com.baize.user.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

	@Bean
	public OpenAPI userOpenAPI() {
		final String bearer = "bearer-jwt";
		return new OpenAPI()
				.info(new Info()
						.title("用户服务 API")
						.description("注册无需 token；其余接口需 Header Authorization: Bearer + JWT（与 auth 服务 jwt.secret 一致）")
						.version("1.0.0"))
				.components(new Components()
						.addSecuritySchemes(bearer, new SecurityScheme()
								.type(SecurityScheme.Type.HTTP)
								.scheme("bearer")
								.bearerFormat("JWT")));
	}
}
