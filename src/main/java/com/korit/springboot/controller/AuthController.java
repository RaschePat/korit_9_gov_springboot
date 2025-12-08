package com.korit.springboot.controller;

import com.korit.springboot.dto.SigninReqDto;
import com.korit.springboot.dto.SignupReqDto;
import com.korit.springboot.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

//AuthenticationController
@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/api/auth/signup")
    public ResponseEntity<String> signup(@Valid @RequestBody SignupReqDto dto){
        authService.duplicatedUsername(dto.getUsername());
        authService.signupUser(dto);
        return ResponseEntity.ok("회원가입완료");
    }

    // 로그인은 토큰(인증을 한 결과)을 "생성"하는 행위이다.
    @PostMapping("/api/auth/signin")
    public ResponseEntity<Map<String, String>> siginin(@Valid @RequestBody SigninReqDto dto) {

        return ResponseEntity.ok(Map.of("accessToken",authService.signin(dto)));
    }

}
