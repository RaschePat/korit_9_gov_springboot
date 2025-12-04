package com.korit.springboot.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ProductMapper {
    // int 쓰는 이유? insert into value's' 이다. insert update delete는 성공 횟수를 반환한다.
    int insertProduct(@Param("product_name") String product_name,
               @Param("size") String size,
               @Param("price") int price);
}
