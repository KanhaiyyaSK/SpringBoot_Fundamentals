package com.example.week_1.config;

import com.example.week_1.Apple;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;


// Explicit way to create the Beans
@Configuration
public class Config {

    // Default Scope of Bean is singleton
    // OBJECT CREATION IS HANDLED BY DEVELOPER BUT DI WILL BE HANDLED BY SPRING BOOT.
    @Bean
    @Scope("prototype")
    Apple getApple(){
        return new Apple();
    }
    @PostConstruct
    void callThisBeforeAppleIsUsed(){
        System.out.println("Creating the apple before use");
    }

    @PreDestroy
    void callThisBeforeDestroy (){
        System.out.println("Destroying the Apple Bean");
    }

}
