package com.korit.springboot.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
// 데이터가 두 개뿐이고 필수이기 때문에 AllArgs 사용
@AllArgsConstructor
public class ValidErrorRespDto {
    // 필수기 때문에 final 붙인다
    private final String fieldName;
    private final String message;

}