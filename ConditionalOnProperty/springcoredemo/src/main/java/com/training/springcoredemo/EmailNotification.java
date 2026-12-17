package com.training.springcoredemo;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@ConditionalOnProperty(name = "notificationservice.active",havingValue = "email")
@Component("emailNotification")
public class EmailNotification implements NotificationService{

	@Override
	public void sendMessage() {
		System.out.println("Email Notification Sent Good Morning Wakeup!!!!!!!!");
		
	}
	
	

}
