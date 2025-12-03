package com.korit.springboot.controller;

import com.korit.springboot.dto.ReqJsonDto2;
import com.korit.springboot.dto.RespJsonDto;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

@CrossOrigin
@RestController
public class ResponseDataController {

    // 응답 데이터 - 문자열
    @GetMapping("/resp/data1")
    public ResponseEntity<String> getString(){
        return ResponseEntity.ok("문자열 응답");
    }

    // 응답 데이터 - MAP
    @GetMapping("/resp/data2")
    public ResponseEntity<Map<String, Object>> getMap(){
        return ResponseEntity.ok(Map.of("key1","value1","key2","value2"));
    }

    // 응답 데이터 - LIST
    @GetMapping("/resp/data3")
    // List<>안에 자료형을 명시할 수 있음
    public ResponseEntity<List<?>> getList(){
    //  return ResponseEntity.ok(List.of("a","b","c"));
        return ResponseEntity.ok(List.of(1,2,3,4));
    }

    // 응답 데이터 - 객체(DTO)
    @GetMapping("/resp/data4")
    public ResponseEntity<RespJsonDto> getPath(){
        RespJsonDto respJsonDto = new RespJsonDto();
        respJsonDto.setName("김민석");
        respJsonDto.setEmail("test@mail");
        respJsonDto.setReqJsonDto2(new ReqJsonDto2());
        return ResponseEntity.ok(respJsonDto);
    }

    // 응답 데이터 - 파일 다운로드
    @GetMapping("/resp/data5/")
    // file명을 param으로 받아옴
    public ResponseEntity<Resource> download(@RequestParam String filename){
        // static folder에 파일 만들기
        Resource resource = new ClassPathResource("static/"+filename);
        System.out.println(resource);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .body(resource);
    }

    // 응답 데이터 - 한글 파일 다운로드
    @GetMapping("/resp/data6/")
    public ResponseEntity<Resource> downloadUTF8(@RequestParam String filename){
        Resource resource = new ClassPathResource("static/"+filename);
        System.out.println(resource);

        String contentDisposition = ContentDisposition.builder("attachment")
                .filename(filename, StandardCharsets.UTF_8)
                .build().toString();

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, contentDisposition)
                .body(resource);
    }
}
