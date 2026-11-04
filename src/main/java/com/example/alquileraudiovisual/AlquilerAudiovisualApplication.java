package com.example.alquileraudiovisual;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class AlquilerAudiovisualApplication {

    public static void main(String[] args) {
        SpringApplication.run(AlquilerAudiovisualApplication.class, args);
    }
}