package com.baize.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "更新用户请求体（账号不可改）")
@Data
public class UserUpdateRequest {

	@Schema(description = "密码", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank
	private String password;

	@Schema(description = "姓名")
	private String name;

	@Schema(description = "年龄", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull
	private Integer age;
}
