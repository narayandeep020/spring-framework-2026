package com.autowire.xmldemo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ConstructorAutowireMain {
	public static void main(String[] args) {

		// constructor auto-wire inject springConfig.xml file

		@SuppressWarnings("resource")
		ApplicationContext context = new ClassPathXmlApplicationContext("springConfig.xml");

		Boat b1 = context.getBean("boatBean", Boat.class);
		b1.displayBoatInfo();
	}
}
