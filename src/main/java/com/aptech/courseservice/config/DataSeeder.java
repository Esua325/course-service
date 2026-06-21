package com.aptech.courseservice.config;

import com.aptech.courseservice.model.Course;
import com.aptech.courseservice.repository.CourseRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedCourses(CourseRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new Course("Spring MVC", "SPR-001", "Build web apps with Spring MVC and Thymeleaf", 6));
                repo.save(new Course("Spring Boot", "SPR-002", "Rapid application development with Spring Boot", 4));
                repo.save(new Course("Spring Security", "SPR-003", "Secure your applications with authentication and authorization", 3));
                repo.save(new Course("Spring WebFlux", "SPR-004", "Reactive programming and non-blocking web apps", 4));
                repo.save(new Course("Microservices", "SPR-005", "Design and deploy cloud-native microservices", 5));
                repo.save(new Course("Spring Data JPA", "SPR-006", "Database integration with JPA and Hibernate", 3));
                System.out.println("✅ Course database seeded with default courses.");
            }
        };
    }
}
