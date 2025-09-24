package demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration

public class Config {
	//@Autowired cannot be used on static members
	
	@Bean
	StudentCollege studentCollege() {
		return new StudentCollege();
	}
}
