package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Basicgitapp3Application {

	public static void main(String[] args) {
		SpringApplication.run(Basicgitapp3Application.class, args);
	}
	
	public void m1() {
		System.out.println("Method 1 details...");
	}
	
	public void m2() {
		System.out.println("Method 2 details...");
	}
	
	public void m2(BasicDTO basicDTO) {
		System.out.println("Method 2 details..."+basicDTO);
	}

}
