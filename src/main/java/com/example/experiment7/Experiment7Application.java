package com.example.experiment7;

import com.example.experiment7.entity.User;
import com.example.experiment7.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Experiment7Application {

    public static void main(String[] args) {
        SpringApplication.run(Experiment7Application.class, args);
    }

    @Bean
    public CommandLineRunner demo(UserRepository repository, org.springframework.security.crypto.password.PasswordEncoder passwordEncoder) {
        return (args) -> {
            if (repository.findByUsername("user1").isEmpty()) {
                repository.save(new User("user1", passwordEncoder.encode("user123"), "ROLE_USER"));
            }
            if (repository.findByUsername("admin1").isEmpty()) {
                repository.save(new User("admin1", passwordEncoder.encode("admin123"), "ROLE_ADMIN"));
            }
        };
    }
}
