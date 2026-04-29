package com.baize.auth.jwt;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtTokenIssuer {

	private final SecretKey secretKey;
	private final long expirationSeconds;

	public JwtTokenIssuer(
			@Value("${jwt.secret}") String secret,
			@Value("${jwt.expiration-seconds}") long expirationSeconds) {
		byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
		if (keyBytes.length < 32) {
			throw new IllegalStateException("jwt.secret 长度至少 32 字节（与 user 服务一致）");
		}
		this.secretKey = new SecretKeySpec(keyBytes, "HmacSHA256");
		this.expirationSeconds = expirationSeconds;
	}

	public String issue(String userId, String account, int role) {
		Date now = new Date();
		Date exp = new Date(now.getTime() + expirationSeconds * 1000L);
		try {
			JWTClaimsSet claims = new JWTClaimsSet.Builder()
					.subject(userId)
					.claim("account", account)
					.claim("role", role)
					.issueTime(now)
					.expirationTime(exp)
					.build();
			SignedJWT jwt = new SignedJWT(new JWSHeader(JWSAlgorithm.HS256), claims);
			jwt.sign(new MACSigner(secretKey));
			return jwt.serialize();
		}
		catch (JOSEException e) {
			throw new IllegalStateException("签发 JWT 失败", e);
		}
	}
}
