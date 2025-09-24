package demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext ac = new ClassPathXmlApplicationContext("myconfig.xml");
		Test t = (Test)ac.getBean("testBean");
		ac.close();
	}
}
