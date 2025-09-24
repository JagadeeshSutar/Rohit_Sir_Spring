package demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext ac = new ClassPathXmlApplicationContext("myconfig.xml");
		Car c = (Car)ac.getBean("jaga");
		System.out.println(c.getName());
		c.start();
	}
}
