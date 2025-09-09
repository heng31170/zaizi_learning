package com.huanf;

import com.spring4all.swagger.EnableSwagger2Doc;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * @author: 35238
 * 功能: content模块的启动类
 * 时间: 2024-03-28 21:21
 */
@EnableSwagger2Doc
@SpringBootApplication
@EnableFeignClients(basePackages={"com.huanf.content.feignclient"})
public class ContentApplication {
    public static void main(String[] args) {
        SpringApplication.run(ContentApplication.class, args);
    }
}