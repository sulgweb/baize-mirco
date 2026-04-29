package com.baize.auth.mapper;

import com.baize.auth.entity.AuthUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface AuthUserMapper {

	AuthUser selectByAccount(String account);

	int updatePassword(@Param("id") String id, @Param("password") String password);
}
