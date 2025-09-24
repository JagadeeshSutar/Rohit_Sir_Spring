package demo;

import org.springframework.stereotype.Component;

@Component(value = "studentBean")
public class Student {
	void print() {
		System.out.println("This is a student class");
	}
}
