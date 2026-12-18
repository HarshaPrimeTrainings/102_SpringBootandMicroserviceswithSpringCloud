package com.training.billingmanagerapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import com.training.billingmanagerapp.processor.BillingProcess;
import com.training.billingmanagerapp.processor.OrderProcess;

@SpringBootApplication
public class BillingmanagerappApplication {

    

	public static void main(String[] args) {
		ApplicationContext ioc = SpringApplication.run(BillingmanagerappApplication.class, args);
		
		OrderProcess order = 	ioc.getBean(OrderProcess.class);
		order.placeOrder();
	}

}
