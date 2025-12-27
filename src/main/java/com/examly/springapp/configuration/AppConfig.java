package com.examly.springapp.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public String applicationName(){
        return "Task Management System";
    }
    @Bean
    public Integer defaultPageSize(){
        return 10;
    }
}
