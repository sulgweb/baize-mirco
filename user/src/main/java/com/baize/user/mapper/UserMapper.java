package com.baize.user.mapper;

import com.baize.user.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper {

	int insert(User user);

	int updateById(User user);

	int deleteById(String id);

	User selectById(String id);

	User selectByAccount(String account);

	List<User> selectAll();
}
