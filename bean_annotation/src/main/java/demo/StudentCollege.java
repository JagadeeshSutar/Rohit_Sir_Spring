package demo;

import org.springframework.beans.factory.annotation.Value;

public class StudentCollege {
	@Value("SAINT")
	private String name;
	
	public String getName() {
		return name;
	}
}
