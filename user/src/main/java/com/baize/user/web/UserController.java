package com.baize.user.web;

import com.baize.user.dto.UserRegisterRequest;
import com.baize.user.dto.UserResponse;
import com.baize.user.dto.UserUpdateRequest;
import com.baize.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "用户", description = "注册与用户管理（JWT）")
@RestController
@RequestMapping("/api/users")
public class UserController {

	/** 仅匹配标准 UUID，避免与 /register 等路径冲突 */
	private static final String UUID_SEGMENT =
			"{id:[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}}";

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@Operation(summary = "用户列表", description = "仅超级管理员、管理员")
	@SecurityRequirement(name = "bearer-jwt")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "成功"),
			@ApiResponse(responseCode = "403", description = "权限不足")
	})
	@GetMapping
	public List<UserResponse> list() {
		return userService.list();
	}

	@Operation(summary = "按 id 查询用户")
	@SecurityRequirement(name = "bearer-jwt")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "成功"),
			@ApiResponse(responseCode = "403", description = "权限不足"),
			@ApiResponse(responseCode = "404", description = "用户不存在")
	})
	@GetMapping("/" + UUID_SEGMENT)
	public UserResponse get(@Parameter(description = "用户 UUID") @PathVariable String id) {
		return userService.getById(id);
	}

	@Operation(summary = "注册", description = "无需 token，默认角色为普通用户")
	@ApiResponses({
			@ApiResponse(responseCode = "201", description = "已注册"),
			@ApiResponse(responseCode = "409", description = "账号已存在")
	})
	@PostMapping("/register")
	@ResponseStatus(HttpStatus.CREATED)
	public UserResponse register(@Valid @RequestBody UserRegisterRequest request) {
		return userService.register(request);
	}

	@Operation(summary = "更新用户", description = "本人或超级管理员")
	@SecurityRequirement(name = "bearer-jwt")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "成功"),
			@ApiResponse(responseCode = "403", description = "权限不足"),
			@ApiResponse(responseCode = "404", description = "用户不存在")
	})
	@PutMapping("/" + UUID_SEGMENT)
	public UserResponse update(
			@Parameter(description = "用户 UUID") @PathVariable String id,
			@Valid @RequestBody UserUpdateRequest request) {
		return userService.update(id, request);
	}

	@Operation(summary = "删除用户", description = "本人或超级管理员")
	@SecurityRequirement(name = "bearer-jwt")
	@ApiResponses({
			@ApiResponse(responseCode = "204", description = "已删除"),
			@ApiResponse(responseCode = "403", description = "权限不足"),
			@ApiResponse(responseCode = "404", description = "用户不存在")
	})
	@DeleteMapping("/" + UUID_SEGMENT)
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@Parameter(description = "用户 UUID") @PathVariable String id) {
		userService.delete(id);
	}
}
