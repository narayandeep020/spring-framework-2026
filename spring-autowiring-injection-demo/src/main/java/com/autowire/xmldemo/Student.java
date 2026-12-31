package com.autowire.xmldemo;

public class Student {

	private int rollno;
	private String name;
	
	// Auto-wiring class
	private Address address;

	private Course course;

	public int getRollno() {
		return rollno;
	}

	public void setRollno(int rollno) {
		this.rollno = rollno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	public void displayInfo() {
		System.out.println("Roll No: " + rollno);
		System.out.println("Name: " + name);
		System.out.println("Address: " + address);
		course.displayCourse();
	}
}
