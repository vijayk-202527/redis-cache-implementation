package com.demo.rediscacheimplementation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class RedisCacheImplementationApplication {

    public static void main(String[] args) {
        SpringApplication.run(RedisCacheImplementationApplication.class, args);
    }

}
