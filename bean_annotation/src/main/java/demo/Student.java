package demo;

import org.springframework.beans.factory.annotation.Value;

public class Student {
	@Value("Rohit")
	private String name;
	
	public String getName() {
		return name;
	}
}
