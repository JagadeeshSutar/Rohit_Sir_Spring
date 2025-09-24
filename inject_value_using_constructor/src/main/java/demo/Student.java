package demo;

import java.util.List;
import java.util.Map;

public class Student {
	private String name;
	private College college;
	private List<String> subjects;
	private Map<String,Integer> marks;
	public Student(String name, College college, List<String> subjects, Map<String, Integer> marks) {
		super();
		this.name = name;
		this.college = college;
		this.subjects = subjects;
		this.marks = marks;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public College getCollege() {
		return college;
	}
	public void setCollege(College college) {
		this.college = college;
	}
	public List<String> getSubjects() {
		return subjects;
	}
	public void setSubjects(List<String> subjects) {
		this.subjects = subjects;
	}
	public Map<String, Integer> getMarks() {
		return marks;
	}
	public void setMarks(Map<String, Integer> marks) {
		this.marks = marks;
	}
	
	
	
}
