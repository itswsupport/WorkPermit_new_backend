package com.ehs.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class EhsApplication implements WebMvcConfigurer {

	public static void main(String[] args) {
		SpringApplication.run(EhsApplication.class, args);
	}
	
	@Override
	  public void addResourceHandlers(ResourceHandlerRegistry registry){
	        registry.addResourceHandler("/ehs/resources/**").addResourceLocations("classpath:/static/");
	      
	        System.out.println("Resource Handler ....");
	    }


}
