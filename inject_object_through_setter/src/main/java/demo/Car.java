package demo;

public class Car {
	private String name;
	private Engine engine;
	
	void start() {
		System.out.println("Car started");
		engine.run();
	}
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Engine getEngine() {
		return engine;
	}
	public void setEngine(Engine engine) {
		this.engine = engine;
	}
	
	
	
	
}
