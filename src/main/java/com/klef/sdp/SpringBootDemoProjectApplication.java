package com.klef.sdp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootDemoProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootDemoProjectApplication.class, args);
        System.out.println("The Project is Running...");
    }
}