package demo;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class Samsung implements Mobile{

	@Override
	public void call() {
		System.out.println("Calling from Samsung");
		
	}
	
}	
