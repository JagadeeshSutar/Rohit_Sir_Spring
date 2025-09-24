package demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Car {
	@Value(value="Audi")
	private String name;
	
//	@Autowired //Field injection
	private Engine engine;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Engine getEngine() {
		return engine;
	}
	
//	@Autowired //Setter Injection
	public void setEngine(Engine engine) {
		this.engine = engine;
	}
	
	public void start() {
		System.out.println(getName()+" Started");
		engine.run();
	}
	
	@Autowired //Constructor injection
	public Car(Engine engine) {
		this.engine = engine;
	}
	
	
}
