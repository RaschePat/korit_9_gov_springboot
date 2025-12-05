package com.korit.springboot.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// entity는 무조건 네개의 어노테이션을 달아야한다.
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity {
    private int userId;
    private String username;
    private String password;
    private String name;
    private String email;
}
