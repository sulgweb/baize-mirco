package com.baize.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "注册请求体（默认角色为普通用户）")
@Data
public class UserRegisterRequest {

	@Schema(description = "登录账号", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank
	private String account;

	@Schema(description = "密码", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank
	private String password;

	@Schema(description = "姓名")
	private String name;

	@Schema(description = "年龄", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull
	private Integer age;
}
