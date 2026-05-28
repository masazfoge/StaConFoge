package com.stacon;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableWebMvc
@ComponentScan(basePackages = {"com.stacon"})
public class StaWebConfig implements WebMvcConfigurer  {


    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
    	System.out.println("StaWebConfig addResourceHandlers");
        registry
          .addResourceHandler("/static/**")
          .addResourceLocations("classpath:/META-INF/static/");
    } 	
}