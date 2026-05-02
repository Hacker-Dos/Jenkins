package com.Hello.demo1;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class WelcomeController {
	
	@RequestMapping("/hello")
	public String hello() {
		return "java application development";
	}
	
	@RequestMapping("/hello1")
	public String hello1()
	{		return "Java full stack application development";
	}
	
	@RequestMapping("/hello2")
	public String hello2()
	{		return "spring boot application developement";
	}
	
	

}
