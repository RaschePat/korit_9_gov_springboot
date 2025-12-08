package com.korit.springboot.dto;

import com.korit.springboot.entity.AuthEntity;
import com.korit.springboot.entity.UserEntity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Data
public class SignupReqDto {

    @Pattern(
            regexp = "^[a-z0-9_-]{5,20}$",
            message = "아이디는 5~20자의 영문 소문자, 숫자, 특수기호(_),(-)만 사용 가능합니다."
    )
    private String username;
    @Pattern(
            regexp = "^(?=.*[A-Za-z])(?=.*\\d)(?=.*[@$!%*#?&])[A-Za-z\\d@$!%*#?&]{8,}$",
            message = "비밀번호는 8자 이상, 영문, 숫자, 특수문자를 모두 포함해야 합니다."
    )
    private String password;
    @Pattern(
            regexp = "^[가-힣]{2,6}$",
            message = "이름은 2~6자의 한글만 입력 가능합니다."
    )
    private String name;
    @Email
    @NotBlank
    private String email;

    public AuthEntity toEntity(BCryptPasswordEncoder passwordEncoder){
        return AuthEntity.builder()
                .username(username)
                .password(passwordEncoder.encode(password))
                .name(name)
                .email(email)
                .build();
    }
}
