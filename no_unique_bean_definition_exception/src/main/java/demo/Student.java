package demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
	@Autowired
	private Mobile mobile;
	
	public void calling() {
		mobile.call();
	}
}
