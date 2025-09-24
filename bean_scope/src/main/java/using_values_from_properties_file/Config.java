package using_values_from_properties_file;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;

@Configuration
@ComponentScan(basePackages = "scope_annotation")
@PropertySource(value =  "classpath:using_values_from_properties_file/data.properties")
public class Config {
	@Bean
	@Scope("prototype")
	Student student() {
		return new Student();
		
	}
	
	//actuator
	
	//REST - representational state transfer
	//resource is exchanged in the form of json or xml
	//uniform interface - means every api has own int
	//
	
	//mvc
	//seperation of concerns
	//model - dao,dto
	//layered architecture
	//stateles 
	//
}
