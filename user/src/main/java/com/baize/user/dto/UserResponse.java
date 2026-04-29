package com.baize.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "用户信息（不含密码）")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

	@Schema(description = "主键 UUID")
	private String id;

	@Schema(description = "登录账号")
	private String account;

	@Schema(description = "姓名")
	private String name;

	@Schema(description = "年龄")
	private Integer age;

	@Schema(description = "角色：0 超管、1 管理员、2 用户")
	private Integer role;
}
