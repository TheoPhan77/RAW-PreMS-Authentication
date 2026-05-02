package com.projetsante.authentication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = {
    "com.projetsante.authentication",
    "com.projet.sante.entity"
})
@ComponentScan(basePackages = {
    "com.projetsante.authentication",
    "com.projet.sante"
})
@EnableJpaRepositories(basePackages = {
    "com.projetsante.authentication.dao.repositories",
    "com.projet.sante.repository"
})
public class AuthenticationServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AuthenticationServiceApplication.class, args);
    }
}
