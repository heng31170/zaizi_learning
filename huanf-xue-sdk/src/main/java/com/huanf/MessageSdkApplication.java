package com.huanf;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author: 35238
 * 功能: sdk模块的启动类
 * 时间: 2024-05-27 21:28
 */
@SpringBootApplication
@MapperScan("com.huanf.mapper")
public class MessageSdkApplication {
    public static void main(String[] args) {
        SpringApplication.run(MessageSdkApplication.class, args);
    }
}