package com.baize.auth.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

	@Bean
	public OpenAPI authOpenAPI() {
		return new OpenAPI()
				.info(new Info()
						.title("认证服务 API")
						.description("登录签发 JWT，供 user 等模块 Bearer 校验（密钥与 user 的 jwt.secret 一致）")
						.version("1.0.0"));
	}
}
