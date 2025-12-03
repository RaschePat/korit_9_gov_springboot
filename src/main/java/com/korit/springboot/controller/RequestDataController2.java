package com.korit.springboot.controller;

import com.korit.springboot.dto.ReqFormDataDto;
import com.korit.springboot.dto.ReqJsonDto2;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@CrossOrigin
@RestController
public class RequestDataController2 {

    // post요청이기 때문에 JSON 형식으로 데이터를 날려야함

    // POST 요청 데이터 받는 방법 1 - Map을 통해 JSON 데이터를 받는 방법
    // key값을 다 외우고 있어야 함
    @PostMapping("/req/data1")
    public ResponseEntity<?> reqPost1(@RequestBody Map<String, Object> data){
        System.out.println(data);
        System.out.println(data.get("additionalProp2"));
        return ResponseEntity.ok().build();
    }

    // POST 요청 데이터 받는 방법 2 - DTO를 통해 JSON 데이터를 받는 방법
    // Get만 하면 됨 DTO가 훨씬 편함
    @PostMapping("/req/data2")
    public ResponseEntity<?> reqPost2(@RequestBody ReqJsonDto2 data){
        System.out.println(data);
        return ResponseEntity.ok().build();
    }

    // POST 요청 데이터 받는 방법 3 - 파일 데이터를 받는 방법
    // 웹에서 첨부파일을 올릴때 쓰는 방식
    // Multipart : 바이너리 데이터 저장할 수 있게 해줌
    // 파일 전송을 위해서는 요청 Content-Type이 꼭 multipart/form-data
    @PostMapping(value = "/req/data3", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> reqPost3(@RequestPart MultipartFile file){
        System.out.println(file.getOriginalFilename());
        return ResponseEntity.ok().build();
    }

    // POST 요청 데이터 받는 방법 4 - 파일 데이터와 다른 데이터 혼합해서 받는 방법
    @PostMapping(value = "/req/data4", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> reqPost4(ReqFormDataDto dto){
        System.out.println(dto);
        System.out.println(dto.getFile().getOriginalFilename());
        return ResponseEntity.ok().build();
    }

    // POST 요청 데이터 받는 방법 5 - 여러 파일 데이터 받는 방법
    @PostMapping(value = "/req/data5", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> reqPost5(@RequestPart("files") List<MultipartFile> files){
        files.forEach(file -> System.out.println(file.getOriginalFilename()));
        return ResponseEntity.ok().build();
    }



    // JSON 관련된 것들은 무조건 @RequestBody 사용함
    // PUT 요청 데이터 받는 방법 - JSON 데이터만 보통 사용
    // @PathVariable int id를 가져와서 어떤 대상을 수정하겠다고 표현
    @PutMapping("/req/data1/{id}")
    public ResponseEntity<?> reqPut(@PathVariable int id, @RequestBody ReqJsonDto2 dto){
        System.out.println(dto);
        return ResponseEntity.ok().build();
    }

    // PATCH 요청 데이터 받는 방법 - JSON 데이터만 보통 사용
    // 부분수정
    @PatchMapping("/req/data1/{id}")
    public ResponseEntity<?> reqPatch(@PathVariable int id,@RequestBody ReqJsonDto2 dto) {
        System.out.println(dto);
        return ResponseEntity.ok().build();
    }

    // DELETE 요청 데이터 받는 방법
    // ID만 받아와서 삭제함
    @DeleteMapping("/req/data1/{id}")
    // +추가) delete는 params가 아닌 data로 받아오기 때문에 JSON형태로 보낸다. JSON을 사용할땐 @RequestBody를 사용한다.
    public ResponseEntity<?> reqDelete(@PathVariable int id, @RequestBody Map<String, Object> data) {
        System.out.println(id);
        System.out.println(data);
        return ResponseEntity.ok().build();
    }
}
