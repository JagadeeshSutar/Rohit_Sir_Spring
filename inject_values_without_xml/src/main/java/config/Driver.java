package config;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import test.Employee;
import test.Person;
import test.Student;

public class Driver {
	public static void main(String[] args) {
		ConfigurableApplicationContext ac = new AnnotationConfigApplicationContext(Configuration.class);
		Person p = (Person) ac.getBean("person");
		System.out.println(p.getName());
		System.out.println(p.getAge());
		
		Employee e = (Employee) ac.getBean("employee");
		System.out.println(e.getId());
		System.out.println(e.getName());
		
		Student s = (Student) ac.getBean("student");
		System.out.println(s.getName());
	}
}
