package com.korit.springboot.mapper;

import com.korit.springboot.entity.AuthEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface AuthMapper {
    int insert(AuthEntity authEntity);
    AuthEntity findUserByUsername(@Param("username") String username);
    AuthEntity findUserByUserId(@Param("userId") int userId);
}