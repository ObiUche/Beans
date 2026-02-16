package com.example.demo.entity;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Config {

    @Bean
    public Product productMilk(){
        return new Product("Milk");
    }

    @Bean
    public Product productCheese(){
        return new Product("Cheese");
    }
}
