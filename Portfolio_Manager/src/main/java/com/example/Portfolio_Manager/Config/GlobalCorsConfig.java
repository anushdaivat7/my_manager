package com.example.Portfolio_Manager.Config;


import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class GlobalCorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {

        registry.addMapping("/**")          // ALL APIs
                .allowedOriginPatterns("*") // ALL frontends
                .allowedMethods("*")        // GET, POST, PUT, DELETE
                .allowedHeaders("*")        // ALL headers
                .allowCredentials(true);    // JWT / cookies
    }
}
