package com.example.week_1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Week1Application implements CommandLineRunner {
	// Dependency Injection
	@Autowired
	Apple apple1;

	@Autowired
	Apple apple2;

	public static void main(String[] args) {
		SpringApplication.run(Week1Application.class, args);

//		MANUAL OBJECT CREATION
//		Apple apple = new Apple();
//		apple.helloApple();
	}

	@Override
	public void run(String... args) throws Exception {
		apple1.helloApple();
		apple2.helloApple();

		System.out.println(apple1.hashCode());
		System.out.println(apple2.hashCode());
	}
}
