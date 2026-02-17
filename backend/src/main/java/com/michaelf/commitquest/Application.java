package com.michaelf.commitquest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

// spring boot application class
@SpringBootApplication
@EnableAsync // enables spring boot to run @Async methods in a separate thread pool
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

}
