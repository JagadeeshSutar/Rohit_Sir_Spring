package demo;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import test.Person;

public class Driver {
	public static void main(String[] args) {
		ConfigurableApplicationContext ac = new ClassPathXmlApplicationContext("myconfig.xml");
		Student s = (Student)ac.getBean("studentBean");
		s.print();
		Person p = (Person)ac.getBean("person");
		p.print();
		
	}
}
