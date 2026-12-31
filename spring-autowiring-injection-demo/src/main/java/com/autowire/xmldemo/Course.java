package com.autowire.xmldemo;

public class Course {

	private String courseCode;
	private String name;
	private int duration;

	public String getCourseCode() {
		return courseCode;
	}

	public void setCourseCode(String courseCode) {
		this.courseCode = courseCode;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	void displayCourse() {
		System.out.println("Course Code: " + courseCode);
		System.out.println("Course Name: " + name + "\n" + "Course Duration: " + duration);
	}
}
