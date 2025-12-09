package com.korit.springboot.service;

import com.korit.springboot.dto.SigninReqDto;
import com.korit.springboot.dto.SignupReqDto;
import com.korit.springboot.entity.AuthEntity;
import com.korit.springboot.entity.UserEntity;
import com.korit.springboot.exception.DuplicatedException;
import com.korit.springboot.jwt.JwtTokenProvider;
import com.korit.springboot.mapper.AuthMapper;
import com.korit.springboot.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final BCryptPasswordEncoder passwordEncoder;
    private final AuthMapper authMapper;
    private final JwtTokenProvider jwtTokenProvider;

    public void signup(SignupReqDto dto) {
        AuthEntity authEntity = dto.toEntity(passwordEncoder);
        authMapper.insert(authEntity);
    }

    public void duplicatedUsername(String username) {
        AuthEntity foundUser = authMapper.findUserByUsername(username);
        if (foundUser != null){
            throw new DuplicatedException("username","이미 존재하는 사용자이름입니다.");
        }
    }

    public String signin(SigninReqDto dto) {
        final String username = dto.getUsername();
        final String password = dto.getPassword();
        final String defaultMessage = "사용자 정보를 확인하세요.";

        // 1. DB에서 사용자 조회
        AuthEntity foundUser = authMapper.findUserByUsername(username);

        // 2. 비밀번호 검증
        if (foundUser == null) {
            throw new UsernameNotFoundException(defaultMessage);
        }
        if (!passwordEncoder.matches(password, foundUser.getPassword())) {
            throw new BadCredentialsException(defaultMessage);
        }

        // 3. JWT 토큰 생성 (실제 토큰!)
        final String accessToken = jwtTokenProvider.createAccessToken(foundUser);

        return accessToken;
    }
}
