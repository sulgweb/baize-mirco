package com.baize.user.security;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.server.ResponseStatusException;

public final class SecurityUtils {

	private SecurityUtils() {
	}

	public static Jwt requireJwt() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth == null || !(auth.getPrincipal() instanceof Jwt jwt)) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "未登录或 token 无效");
		}
		return jwt;
	}

	public static String currentUserId() {
		return requireJwt().getSubject();
	}

	public static int currentRoleCode() {
		Object role = requireJwt().getClaim("role");
		if (role instanceof Number n) {
			return n.intValue();
		}
		throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "token 缺少角色信息");
	}
}
