package com.baize.user.bootstrap;

import com.baize.user.domain.UserRole;
import com.baize.user.entity.User;
import com.baize.user.mapper.UserMapper;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * 开发用默认超管（若不存在则创建）。生产环境请删除或关闭并自行管理账号。
 */
@Component
@Order(1000)
public class SuperAdminSeedRunner implements ApplicationRunner {

	public static final String SEED_ACCOUNT = "superadmin";
	public static final String SEED_PASSWORD = "admin123";

	private final UserMapper userMapper;
	private final PasswordEncoder passwordEncoder;

	public SuperAdminSeedRunner(UserMapper userMapper, PasswordEncoder passwordEncoder) {
		this.userMapper = userMapper;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public void run(ApplicationArguments args) {
		if (userMapper.selectByAccount(SEED_ACCOUNT) != null) {
			return;
		}
		User user = User.builder()
				.id("00000000-0000-4000-8000-000000000001")
				.account(SEED_ACCOUNT)
				.password(passwordEncoder.encode(SEED_PASSWORD))
				.name("超级管理员")
				.age(0)
				.role(UserRole.SUPER_ADMIN.getCode())
				.build();
		userMapper.insert(user);
	}
}
