package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
//        System.out.println("Number of thread : " + Thread.getAllStackTraces().size());
//        Thread.getAllStackTraces()
//                .keySet()
//                .forEach(thread ->
//                        System.out.println(thread.getName()));
    }


}
