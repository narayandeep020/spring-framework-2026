package com.autowire.xmldemo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TypeAutowireMain {

	public static void main(String[] args) {

		// byName auto-wire inject springContext.xml file
		// byType auto-wire inject applicationContext.xml file

		@SuppressWarnings("resource")
		ApplicationContext context = new ClassPathXmlApplicationContext("springContext.xml");

		Student std = context.getBean("stdId", Student.class);
		std.displayInfo();

	}

}
