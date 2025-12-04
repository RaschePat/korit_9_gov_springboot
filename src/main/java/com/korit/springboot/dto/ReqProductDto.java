package com.korit.springboot.dto;

import lombok.Data;

@Data
public class ReqProductDto {
    public String product_name;
    public String size;
    public int price;
}
