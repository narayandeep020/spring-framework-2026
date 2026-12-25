package com.setter.injection;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SetterMainDemo {

	public static void main(String[] args) {

		try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationConfig.xml")) {

			Employee e1 = context.getBean("empBean1", Employee.class);
			e1.displayInfo();
			e1.displayInfoWithAddress();

			System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

			QuestionWithCollection qc1 = context.getBean("question1", QuestionWithCollection.class);
			qc1.displayCollectionInfo();

			System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

			QuestionWithCollection2 qc2 = context.getBean("question2", QuestionWithCollection2.class);
			qc2.displayCollection2Info();

			System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

			QuestionWithMap map1 = context.getBean("question3", QuestionWithMap.class);
			map1.displayMapInfo();

			System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

			QuestionWithMap2 map2 = context.getBean("question4", QuestionWithMap2.class);
			map2.displayMap2Info();
		}
	}

}
