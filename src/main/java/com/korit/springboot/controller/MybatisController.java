package com.korit.springboot.controller;

import com.korit.springboot.dto.ReqProductDto;
import com.korit.springboot.dto.ReqStudyDto;
import com.korit.springboot.mapper.ProductMapper;
import com.korit.springboot.mapper.StudyMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class MybatisController {

    // 인스턴스가 생성되고 주입된다.
    @Autowired
    private StudyMapper studyMapper;

    @Autowired
    private ProductMapper productMapper;

    @PostMapping("/mybatis/study")
    public ResponseEntity<?> insert(@RequestBody Map<String, Object> reqMap){
        studyMapper.insert((String) reqMap.get("name"), (Integer) reqMap.get("age"));
        return ResponseEntity.ok().build();
    }

    // dto를 사용하면 다운캐스팅할 필요가 없다.
    @PostMapping("/mybatis/study2")
    public ResponseEntity<?> insert(@RequestBody ReqStudyDto reqMap){
        studyMapper.insert(reqMap.getName(), reqMap.getAge());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/mybatis/study/names")
    public ResponseEntity<List<String>> getNames(){
        return ResponseEntity.ok(studyMapper.findAllName());
    }

    @GetMapping("/mybatis/study")
    public ResponseEntity<List<Map<String,Object>>> getAll(){
        return ResponseEntity.ok(studyMapper.findAll());
    }



    @PostMapping("/mybatis/product")
    public ResponseEntity<?> insertProduct(@RequestBody ReqProductDto proDto){
        productMapper.insertProduct(proDto.getProduct_name(), proDto.getSize(), proDto.getPrice());
        return ResponseEntity.ok().build();
    }

}
