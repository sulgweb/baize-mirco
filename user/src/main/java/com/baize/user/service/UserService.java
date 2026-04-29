package com.baize.user.service;

import com.baize.user.domain.UserRole;
import com.baize.user.dto.UserRegisterRequest;
import com.baize.user.dto.UserResponse;
import com.baize.user.dto.UserUpdateRequest;
import com.baize.user.entity.User;
import com.baize.user.mapper.UserMapper;
import com.baize.user.security.SecurityUtils;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {

	private final UserMapper userMapper;
	private final PasswordEncoder passwordEncoder;

	public UserService(UserMapper userMapper, PasswordEncoder passwordEncoder) {
		this.userMapper = userMapper;
		this.passwordEncoder = passwordEncoder;
	}

	public List<UserResponse> list() {
		int role = SecurityUtils.currentRoleCode();
		if (role != UserRole.SUPER_ADMIN.getCode() && role != UserRole.ADMIN.getCode()) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "仅超级管理员或管理员可查看用户列表");
		}
		return userMapper.selectAll().stream().map(this::toResponse).toList();
	}

	public UserResponse getById(String id) {
		int role = SecurityUtils.currentRoleCode();
		String selfId = SecurityUtils.currentUserId();
		if (role != UserRole.SUPER_ADMIN.getCode()
				&& role != UserRole.ADMIN.getCode()
				&& !selfId.equals(id)) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "仅本人或管理员/超管可查看该用户");
		}
		User user = userMapper.selectById(id);
		if (user == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "用户不存在");
		}
		return toResponse(user);
	}

	@Transactional
	public UserResponse register(UserRegisterRequest request) {
		if (userMapper.selectByAccount(request.getAccount()) != null) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "账号已存在");
		}
		User user = User.builder()
				.id(UUID.randomUUID().toString())
				.account(request.getAccount())
				.password(passwordEncoder.encode(request.getPassword()))
				.name(request.getName())
				.age(request.getAge())
				.role(UserRole.USER.getCode())
				.build();
		userMapper.insert(user);
		return toResponse(user);
	}

	@Transactional
	public UserResponse update(String id, UserUpdateRequest request) {
		assertSelfOrSuperAdmin(id);
		User existing = userMapper.selectById(id);
		if (existing == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "用户不存在");
		}
		User toUpdate = User.builder()
				.id(id)
				.account(existing.getAccount())
				.password(passwordEncoder.encode(request.getPassword()))
				.name(request.getName())
				.age(request.getAge())
				.role(existing.getRole())
				.build();
		userMapper.updateById(toUpdate);
		return toResponse(userMapper.selectById(id));
	}

	@Transactional
	public void delete(String id) {
		assertSelfOrSuperAdmin(id);
		int rows = userMapper.deleteById(id);
		if (rows == 0) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "用户不存在");
		}
	}

	private void assertSelfOrSuperAdmin(String targetUserId) {
		int role = SecurityUtils.currentRoleCode();
		String selfId = SecurityUtils.currentUserId();
		if (role == UserRole.SUPER_ADMIN.getCode()) {
			return;
		}
		if (selfId.equals(targetUserId)) {
			return;
		}
		throw new ResponseStatusException(HttpStatus.FORBIDDEN, "仅本人或超级管理员可更新/删除该用户");
	}

	private UserResponse toResponse(User user) {
		return UserResponse.builder()
				.id(user.getId())
				.account(user.getAccount())
				.name(user.getName())
				.age(user.getAge())
				.role(user.getRole())
				.build();
	}
}
