package com.surge.server;

import org.babyfish.jimmer.client.EnableImplicitApi;
import org.babyfish.jimmer.sql.EnableDtoGeneration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableDtoGeneration
@EnableImplicitApi
public class SurgeServerApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(SurgeServerApplication.class, args);
    }
    
}
