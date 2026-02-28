package com.ecommerce.project.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Marks this class as a Spring configuration class
@Configuration
public class AppConfig {

    @Bean   // Registers ModelMapper as a Spring Bean in IOC container
    public ModelMapper modelMapper(){

        // Creates and returns ModelMapper instance
        // Used for DTO ↔ Entity mapping across application
        return new ModelMapper();
    }


}
