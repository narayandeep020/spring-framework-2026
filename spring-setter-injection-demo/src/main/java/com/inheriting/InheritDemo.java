package com.inheriting;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class InheritDemo {

	public static void main(String[] args) {

		try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("inheritConfig.xml")) {

			Staff s1 = context.getBean("staff2", Staff.class);
			s1.show();
		}
	}

}
