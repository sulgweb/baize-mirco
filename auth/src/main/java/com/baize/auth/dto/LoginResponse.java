package com.baize.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "登录响应（JWT）")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {

	@Schema(description = "访问令牌，请求头 Authorization: Bearer + 本字段")
	private String accessToken;

	@Schema(description = "通常为 Bearer")
	private String tokenType;

	@Schema(description = "过期时间（秒）")
	private long expiresIn;
}
