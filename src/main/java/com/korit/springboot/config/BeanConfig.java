package com.korit.springboot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    public class A{
        public A() {
            System.out.println("A 클래스 생성");
        }

        public void print(){
            System.out.println("print 호출");
        }
    }

    @Bean
    public A bb() {
        System.out.println("a 호출");
        return new A();
    }

}
