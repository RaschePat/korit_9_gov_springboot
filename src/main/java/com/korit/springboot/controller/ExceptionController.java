package com.korit.springboot.controller;

import com.korit.springboot.dto.ValidErrorRespDto;
import com.korit.springboot.exception.DuplicatedException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.View;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class ExceptionController {

    private final View error;

    public ExceptionController(View error) {
        this.error = error;
    }

    // 예외처리
    @ExceptionHandler(SQLIntegrityConstraintViolationException.class)
    public ResponseEntity<String> duplicatedException(SQLIntegrityConstraintViolationException e) {
        e.printStackTrace();
        return ResponseEntity.badRequest().body(e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<ValidErrorRespDto>> validException(MethodArgumentNotValidException e){
        // 에러의 키값과 메세지를 묶어 맵으로 만들어서 프론트가 보기 좋게 한다.
//        Map<String, String> errorMap = new LinkedHashMap<>();
//        e.getFieldErrors().forEach(error -> {
//            errorMap.put(error.getField(),error.getDefaultMessage());
//        });

        // 각 에러들을 리스트로 가져와서 validErrorResponseDto로 변환
        List<ValidErrorRespDto> errors = e.getFieldErrors()
                .stream()
                .map(error -> new ValidErrorRespDto(error.getField(), error.getDefaultMessage()))
                .toList();
        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(DuplicatedException.class)
    public ResponseEntity<ValidErrorRespDto> duplicatedException(DuplicatedException e){
        return ResponseEntity.badRequest().body(e.getValidErrorRespDto());
    }

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<Map<String, String>> authenticationException(UsernameNotFoundException e) {
        return ResponseEntity.badRequest().body(Map.of("message",e.getMessage()));
    }


    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<Map<String, String>> authenticationException(BadCredentialsException e) {
        return ResponseEntity.badRequest().body(Map.of("message",e.getMessage()));
    }

}