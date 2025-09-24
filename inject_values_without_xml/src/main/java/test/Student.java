package test;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
	@Value(value="Kruthik")
	private String name;
	
	public String getName() {
		return name;
	}
}
