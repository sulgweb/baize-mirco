package com.baize.auth.entity;

import lombok.Data;

@Data
public class AuthUser {

	private String id;
	private String account;
	private String password;
	private Integer role;
}
