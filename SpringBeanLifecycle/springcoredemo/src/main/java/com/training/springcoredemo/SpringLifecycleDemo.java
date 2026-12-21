package com.training.springcoredemo;

import java.util.Scanner;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class SpringLifecycleDemo {

	SpringLifecycleDemo(){
		System.out.println("Constructor");
	}
	
	@PostConstruct
	void postconstrucdemo() {
		System.out.println("****** PostConstruct ******");
	}
	
	
	void customethod() {
		System.out.println("****** custom method ******");
		Scanner sc = new Scanner(System.in);
		System.out.println(sc.next());
	}
	
	@PreDestroy
	void predestroy() {
		System.out.println("****** PreDestroy ******");
	}
}
