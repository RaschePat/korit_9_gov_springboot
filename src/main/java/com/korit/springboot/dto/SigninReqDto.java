package com.korit.springboot.dto;

import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class SigninReqDto {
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
}
