package com.amigoscode.springboot;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    CommandLineRunner runner(SoftwareEngineerRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new SoftwareEngineer("James", "JS, react, Node"));
                repository.save(new SoftwareEngineer("Jamila", "java, Spring, Spring-boot"));
            }
        };
    }
}
