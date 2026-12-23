package com.training.springwebmvcdemo.controller;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class DemoController {
	
	@RequestMapping("/hello")
	public String greetuser() {
		return "greet";
	}
	

	@RequestMapping(path = {"/home","/"})
	public String home() {
		return "home";
	}
	
}
