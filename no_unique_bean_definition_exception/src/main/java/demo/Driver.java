package demo;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ConfigurableApplicationContext ac = new AnnotationConfigApplicationContext(Config.class);
		
		Student s = (Student)ac.getBean("student");
		s.calling();
		
		System.out.println("---------------------------");
		
		Employee e = (Employee)ac.getBean("employee");
		e.calling();
		
	}
}
