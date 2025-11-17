package com.MyBlog;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BlogingApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(BlogingApiApplication.class, args);
	}

   @Bean
	public ModelMapper modelmapper(){
		return new ModelMapper();
   }
}
