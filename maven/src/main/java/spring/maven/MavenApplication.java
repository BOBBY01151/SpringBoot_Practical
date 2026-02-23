package spring.maven;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@SpringBootApplication
@RestController

public class MavenApplication {

	public static void main(String[] args) {
		SpringApplication.run(MavenApplication.class, args);
	}

	@GetMapping("/greet/{name}") 
	public String greetUser( 
		@PathVariable String name ,
		@RequestParam (required = false) String message 
	) {
		if (message == null || message.trim().isEmpty()) {
			return "hello " + name + " Welcome to spring boot !"  ;
		}
		 return "Hello " + name + "!" + message ;
		
	}
	

}
