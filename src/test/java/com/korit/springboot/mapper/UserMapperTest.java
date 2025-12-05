package com.korit.springboot.mapper;

import com.korit.springboot.entity.UserEntity;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
public class UserMapperTest {

    @Autowired
    private UserMapper userMapper;

    // 테스트 주도형 개발
    @Test
    void insertTest() {
        UserEntity userEntity = UserEntity.builder()
                .username("test")
                .password("1234")
                .name("김민석")
                .email("test@gmail.com")
                .build();

        int successCount = userMapper.insert(userEntity);
        System.out.println(successCount);
        Assertions.assertThat(successCount).isEqualTo(1);
    }

    @Test
    void findUserByUsernameTest(){
        UserEntity foundUser = userMapper.findUserByUsername("rasche");
        System.out.println(foundUser);
    }
}
