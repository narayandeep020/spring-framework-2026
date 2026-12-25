package com.constructor.injection;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ConstructorInjectionDemo {

	public static void main(String[] args) {

		try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml")) {

			// Question Class List <String>
			QuestionListString list1 = context.getBean("questionList1", QuestionListString.class);
			list1.displayList1Info();

			System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~`");

			// Question Class List <Answer>
			QuestionListClass list2 = context.getBean("questionList2", QuestionListClass.class);
			list2.displayList2Info();

			System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~`");

			// Question Class Map With <String, String>
			QuestionMapString map1 = context.getBean("questionMap1", QuestionMapString.class);
			map1.displayMapInfo();

			System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~`");

			// Question Class Map With <AnswerMap, UserMap>
			QuestionMapClass map2 = context.getBean("questionMap2", QuestionMapClass.class);
			map2.displayMap2Info();

		}
	}

}
