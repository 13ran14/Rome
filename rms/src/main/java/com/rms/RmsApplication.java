package com.rms;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 中介房源管理系统 - 启动类
 * 
 * @author RMS
 * @since 2024-01-01
 */
@SpringBootApplication
@MapperScan("com.rms.mapper")
public class RmsApplication {

    public static void main(String[] args) {
        SpringApplication.run(RmsApplication.class, args);
        System.out.println("===========================================");
        System.out.println("   中介房源管理系统启动成功！");
        System.out.println("   访问地址: http://localhost:8080/api");
        System.out.println("===========================================");
    }
}
