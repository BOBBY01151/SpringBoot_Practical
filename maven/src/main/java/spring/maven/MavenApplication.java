package spring.maven;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RestController

public class MavenApplication {

	public static void main(String[] args) {
		SpringApplication.run(MavenApplication.class, args);
	}

	@GetMapping("/hello") 
		public String rootEndpoint() {
			String message = "hello world " ;
			return message ;
		}
	

}
