package com.baize.user.domain;

/**
 * 用户角色：0 超级管理员、1 管理员、2 普通用户。
 */
public enum UserRole {

	SUPER_ADMIN(0),
	ADMIN(1),
	USER(2);

	private final int code;

	UserRole(int code) {
		this.code = code;
	}

	public int getCode() {
		return code;
	}

	public static UserRole fromCode(int code) {
		for (UserRole r : values()) {
			if (r.code == code) {
				return r;
			}
		}
		throw new IllegalArgumentException("未知角色: " + code);
	}
}
