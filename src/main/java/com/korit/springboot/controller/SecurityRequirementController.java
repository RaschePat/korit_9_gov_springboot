package com.korit.springboot.controller;

import com.korit.springboot.security.PrincipalUser;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SecurityRequirementController {

    @Operation(security = @SecurityRequirement(name = "Bearer Authentication"))
    @GetMapping("/api/security")
    public ResponseEntity<?> get(@AuthenticationPrincipal PrincipalUser principalUser) {
        System.out.println(principalUser.getUserId());
        PrincipalUser principalUser2 = (PrincipalUser) SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal();
        System.out.println(principalUser2.getUserId());
        System.out.println(principalUser2.getAuthEntity());
        return ResponseEntity.ok("응답");
    }

    @GetMapping("/api/security/data")
    public ResponseEntity<String> getData(@RequestParam int index){

        List<String> data = List.of("a","b","c","d");

        return ResponseEntity.ok(data.get(index));
    }
}