package com.baize.user.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "用户")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

	@Schema(description = "主键 UUID")
	private String id;

	@Schema(description = "登录账号")
	private String account;

	@Schema(description = "密码")
	private String password;

	@Schema(description = "姓名")
	private String name;

	@Schema(description = "年龄")
	private Integer age;

	@Schema(description = "角色：0 超管、1 管理员、2 用户")
	private Integer role;
}
