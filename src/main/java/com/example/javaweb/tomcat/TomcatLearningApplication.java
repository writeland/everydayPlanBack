package com.example.javaweb.tomcat;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@SpringBootApplication
@ServletComponentScan(basePackages = {"com.example.javaweb.tomcat", "com.example.javaweb.account"})
public class TomcatLearningApplication {
    public static void main(String[] args) {
        SpringApplication.run(TomcatLearningApplication.class, args);
    }
}
