package com.jsp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

@Configuration
@ComponentScan(basePackages = "com.jsp")
public class Myconfig {
	@Bean
	public EntityManagerFactory entityManagerFactory() {
		return Persistence.createEntityManagerFactory("jsp");  //it is a heavy object so we can the object only once
		
	}
	@Bean
	public EntityManager entityManager()
	{
		return entityManagerFactory().createEntityManager();
	}
}
