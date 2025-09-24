package demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Employee {
	@Qualifier(value="nokia")
	@Autowired
	private Mobile mobile;
	
	public void calling() {
		mobile.call();
	}
}
