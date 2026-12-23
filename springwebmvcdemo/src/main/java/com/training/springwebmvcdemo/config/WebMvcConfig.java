package com.training.springwebmvcdemo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
public class WebMvcConfig {
 
	@Bean
	public ViewResolver initViewResolver() {
		InternalResourceViewResolver iv = new InternalResourceViewResolver();
		iv.setPrefix("/views/"); 
		iv.setSuffix(".html");
		return iv;
	}
}
// greet
// static/views/greet.html

//static

//templated
//vstatic/vies//home.html