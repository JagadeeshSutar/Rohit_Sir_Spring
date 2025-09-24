package test;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Employee {
	private String name;
	private int id;
	public String getName() {
		return name;
	}
	@Value(value="Syan")
	public void setName(String name) {
		this.name = name;
	}
	public int getId() {
		return id;
	}
	
	@Value(value="8")
	public void setId(int id) {
		this.id = id;
	}
	
	
}
