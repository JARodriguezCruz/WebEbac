package com.ebac.modulo67.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
// CORRECCIÓN: se añaden los imports que faltaban
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class PasswordConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
