package com.training.springcoredemo;

import com.training.springcoredemo.util.LangUtil;

import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.training.springcoredemo.Product;

import com.training.springcoredemo.util.LangUtil;

@SpringBootApplication
@ComponentScan(basePackages = {"com.training.springcoredemo","org.training.springcoredemo"})
public class SpringcoredemoApplication {

    private final Greet greet;

    SpringcoredemoApplication(Greet greet) {
        this.greet = greet;
    }

	public static void main(String[] args) {
		ApplicationContext ioc = SpringApplication.run(SpringcoredemoApplication.class, args);
		
		SpringLifecycleDemo sbl = ioc.getBean(SpringLifecycleDemo.class);
		sbl.customethod();
		
		
		
		
		//Greet grt = ioc.getBean(Greet.class);
		//grt.getNotificationService().sendMessage();
		
		
		/**	Adress addr = ioc.getBean(Adress.class);
		addr.setCity("HYD");
		addr.setState("TS");
		addr.setZipcode("500081");
		
		User u = ioc.getBean(User.class);
		u.setUid(1);
		u.setName("vivek");
		
		//u.setAddr(addr); 
		
		System.out.println(u);
		
		
		LangUtil lu = ioc.getBean(LangUtil.class);
		lu.setLid(1);
		lu.setLang("en");
		System.out.println(lu);

		Product p = ioc.getBean(Product.class);
		p.setPid(1);
		p.setName("electronics");
		p.setPrice(20);*/
		

	}

}
