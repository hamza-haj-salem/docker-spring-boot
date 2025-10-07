package com.hamza.tn;

import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DockerSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(DockerSpringBootApplication.class, args);
	}
	
	@GetMapping("/test")								
	public Map<String,Object> test(){					
		Map<String,Object> data = new HashMap<>();				
		data.put("name", "hamza");						
		data.put("location", 123); 										
														
		return data;    								
	}

}
