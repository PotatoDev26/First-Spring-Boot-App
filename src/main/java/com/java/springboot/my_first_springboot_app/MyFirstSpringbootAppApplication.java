package com.java.springboot.my_first_springboot_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyFirstSpringbootAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(MyFirstSpringbootAppApplication.class, args);
		System.out.println("Hello Web World!");
	}

}
