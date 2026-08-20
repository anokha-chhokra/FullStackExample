package com.fullstack.Full_Stack;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FullStackApplication {

	//include Logback class to create and view logs
	public static final Logger logger = LoggerFactory.getLogger(FullStackApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(FullStackApplication.class, args);
		logger.info("Application started!"); //implementation of Logback class
	}

}
