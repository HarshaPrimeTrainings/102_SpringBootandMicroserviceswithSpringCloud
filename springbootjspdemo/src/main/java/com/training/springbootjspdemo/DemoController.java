package com.training.springbootjspdemo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class DemoController {

	@RequestMapping("/greet")
	public String greet() {
		return "greet";
	}
	
	
	@RequestMapping("/demo")
	public ModelAndView sendMessage() {
		ModelAndView mav = new ModelAndView();
		mav.addObject("msg","This is from Controller");
		
		mav.setViewName("demo");
		return mav;
		
	}
	
	@RequestMapping("/user")
	public ModelAndView userdetaisl() {
		ModelAndView mav = new ModelAndView();
		
		User u = new User(1, "vivek", "HYD");
		
		mav.addObject("usr",u);
		
		mav.setViewName("userdetails");
		
		
		return mav;
	}
	
	
	// /WEB-INF/greet.jsp
}
