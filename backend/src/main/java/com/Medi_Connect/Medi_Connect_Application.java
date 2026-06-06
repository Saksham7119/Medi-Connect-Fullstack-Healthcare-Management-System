package com.Medi_Connect;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Medi_Connect_Application {

    public static void main(String[] args) {
        SpringApplication.run(Medi_Connect_Application.class, args);
        System.out.println("Medi-Connect Backend is running on http://localhost:8080");
    }

}
