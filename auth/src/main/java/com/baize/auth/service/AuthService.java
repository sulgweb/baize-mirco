package com.baize.auth.service;

import com.baize.auth.dto.LoginRequest;
import com.baize.auth.dto.LoginResponse;
import com.baize.auth.entity.AuthUser;
import com.baize.auth.jwt.JwtTokenIssuer;
import com.baize.auth.mapper.AuthUserMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

	private final AuthUserMapper authUserMapper;
	private final JwtTokenIssuer jwtTokenIssuer;
	private final PasswordEncoder passwordEncoder;
	private final long expirationSeconds;

	public AuthService(
			AuthUserMapper authUserMapper,
			JwtTokenIssuer jwtTokenIssuer,
			PasswordEncoder passwordEncoder,
			@Value("${jwt.expiration-seconds}") long expirationSeconds) {
		this.authUserMapper = authUserMapper;
		this.jwtTokenIssuer = jwtTokenIssuer;
		this.passwordEncoder = passwordEncoder;
		this.expirationSeconds = expirationSeconds;
	}

	public LoginResponse login(LoginRequest request) {
		AuthUser user = authUserMapper.selectByAccount(request.getAccount());
		if (user == null) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "账号或密码错误");
		}
		String stored = user.getPassword();
		String raw = request.getPassword();
		if (passwordEncoder.matches(raw, stored)) {
			// BCrypt 校验通过
		}
		else if (isLegacyPlaintext(stored) && stored.equals(raw)) {
			authUserMapper.updatePassword(user.getId(), passwordEncoder.encode(raw));
		}
		else {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "账号或密码错误");
		}
		String token = jwtTokenIssuer.issue(user.getId(), user.getAccount(), user.getRole());
		return new LoginResponse(token, "Bearer", expirationSeconds);
	}

	private static boolean isLegacyPlaintext(String stored) {
		if (stored == null || stored.isEmpty()) {
			return false;
		}
		return !stored.startsWith("$2a$") && !stored.startsWith("$2b$") && !stored.startsWith("$2y$");
	}
}
