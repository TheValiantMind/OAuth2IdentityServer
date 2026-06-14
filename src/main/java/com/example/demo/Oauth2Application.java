/**
 * Copyright (c) 2026 V K Deewakar. All Rights Reserved.
 */
package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Oauth2Application {

    public static void main(String[] args) {
        SpringApplication.run(Oauth2Application.class, args);
        System.out.println("Application is running..");
    }
}