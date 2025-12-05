package com.korit.springboot.service;

import com.korit.springboot.dto.CreateUserReqDto;
import com.korit.springboot.entity.UserEntity;
import com.korit.springboot.exception.DuplicatedException;
import com.korit.springboot.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.MethodParameter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import javax.naming.Binding;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserMapper userMapper;

    // 어떤 오류가 뜨던 롤백해라
    @Transactional(rollbackFor = Exception.class)
    public int createUser(CreateUserReqDto dto) {
        UserEntity userEntity = dto.toEntity();
        System.out.println(userEntity);
        userMapper.insert(userEntity);
        System.out.println(userEntity);
        return userEntity.getUserId();
    }

    public void duplicatedUsername(String username) {
        UserEntity foundUser = userMapper.findUserByUsername(username);
//        if (foundUser != null){
//            MethodParameter methodParameter = null;
//            BindingResult bindingResult = new BeanPropertyBindingResult(foundUser, "");
//            FieldError fieldError = new FieldError("username","username","이미 사용 중인 사용자 이름입니다.");
//            bindingResult.addError(fieldError);
//            // 호출한 지점으로 미룬다.
//            throw new MethodArgumentNotValidException(methodParameter, bindingResult);
//        }
        if (foundUser != null){
            throw new DuplicatedException("username","이미 존재하는 사용자이름입니다.");
        }
    }
}
