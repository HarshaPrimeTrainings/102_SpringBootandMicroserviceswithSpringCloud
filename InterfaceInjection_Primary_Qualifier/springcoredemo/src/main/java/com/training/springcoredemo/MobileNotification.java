package com.training.springcoredemo;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component("mblnotification")
public class MobileNotification implements NotificationService{

	@Override
	public void sendMessage() {
		System.out.println("Mobile Notification Sent Good Morning Wakeup!!!!!!!!");
		
	}

	

}
