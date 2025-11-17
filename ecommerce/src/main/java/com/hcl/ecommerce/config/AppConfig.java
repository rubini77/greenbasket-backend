package com.hcl.ecommerce.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Application configuration class for defining beans.
 * <p>
 * Provides a {@link ModelMapper} bean for mapping between objects,
 * which can be injected wherever needed in the application.
 */
@Configuration
public class AppConfig {

    /**
     * Creates and returns a {@link ModelMapper} bean.
     *
     * @return a new instance of ModelMapper
     */
    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

}
