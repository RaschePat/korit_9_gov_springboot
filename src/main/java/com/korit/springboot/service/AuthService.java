package com.korit.springboot.service;

import com.korit.springboot.dto.CreateUserReqDto;
import com.korit.springboot.dto.SigninReqDto;
import com.korit.springboot.dto.SignupReqDto;
import com.korit.springboot.entity.AuthEntity;
import com.korit.springboot.entity.UserEntity;
import com.korit.springboot.exception.DuplicatedException;
import com.korit.springboot.mapper.AuthMapper;
import com.korit.springboot.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final BCryptPasswordEncoder passwordEncoder;
    private final AuthMapper authMapper;
    private final UserMapper userMapper;


    @Transactional(rollbackFor = Exception.class)
    public void signupUser(SignupReqDto dto) {
        AuthEntity authEntity = dto.toEntity(passwordEncoder);
        authMapper.insert(authEntity);
    }

    public void duplicatedUsername(String username){
        AuthEntity foundUser = authMapper.findUserByUsername(username);
        if (foundUser != null){
            throw new DuplicatedException("username","이미 존재하는 사용자명입니다.");
        }
    }

    public String signin(SigninReqDto dto) {
        final String username = dto.getUsername();
        final String password = dto.getPassword();
        final String defaultMessage = "사용자 정보를 확인하세요.";
        AuthEntity foundUser = authMapper.findUserByUsername(username);
        if (foundUser == null){
            throw new UsernameNotFoundException(defaultMessage);
        }
        if (!passwordEncoder.matches(password, foundUser.getPassword())){
            throw new BadCredentialsException(defaultMessage);
        }
        // 토큰 생성
        final String accessToken = "정상 로그인으로 생성된 JWT 토큰";

        return accessToken;
    }
}
