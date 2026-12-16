package com.learning.recipeapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration;

// Users and logins are handled by the app itself (JWT), so stop Spring Boot creating
// a fallback in-memory user with a generated password that is written to the log.
@SpringBootApplication(exclude = UserDetailsServiceAutoConfiguration.class)
public class RecipeApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(RecipeApiApplication.class, args);
    }

}
