package com.baize.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Schema(description = "登录请求")
@Data
public class LoginRequest {

	@Schema(description = "账号", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank
	private String account;

	@Schema(description = "密码", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank
	private String password;
}
