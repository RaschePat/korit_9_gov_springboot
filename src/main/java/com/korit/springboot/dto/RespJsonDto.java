package com.korit.springboot.dto;

import lombok.Data;

import java.util.List;

@Data
public class RespJsonDto {
    private String name;
    private String email;
    private List<String> strs;
    private ReqJsonDto2 reqJsonDto2; // 다른 dto의 값을 가져와 사용 가능

}
