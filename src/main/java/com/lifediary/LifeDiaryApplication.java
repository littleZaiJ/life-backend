package com.lifediary;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * 生命日记应用主类
 */
@SpringBootApplication
@EnableJpaAuditing
public class LifeDiaryApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(LifeDiaryApplication.class, args);
    }
}
