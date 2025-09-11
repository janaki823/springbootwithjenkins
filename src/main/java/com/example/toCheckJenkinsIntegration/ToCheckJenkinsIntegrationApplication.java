package com.example.toCheckJenkinsIntegration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class ToCheckJenkinsIntegrationApplication {
	  @GetMapping("/")
	    public String hello() {
	        return "Hello from Spring Boot + Jenkins!";
	    }
	  
	  

	public static void main(String[] args) {
		SpringApplication.run(ToCheckJenkinsIntegrationApplication.class, args);
	}

}
