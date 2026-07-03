package com.technova;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class TechNovaApplication {

    public static void main(String[] args) {
        SpringApplication.run(TechNovaApplication.class, args);
    }
}
