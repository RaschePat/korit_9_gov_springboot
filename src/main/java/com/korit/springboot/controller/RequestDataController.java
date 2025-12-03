package com.korit.springboot.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RequestDataController {

    // GET /req/data 메서드명: reqGet
    @GetMapping("/req/data")
    public ResponseEntity<?> reqGet(){
        return ResponseEntity.ok(null);
    }
}
