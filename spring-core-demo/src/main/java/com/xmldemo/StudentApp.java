package com.xmldemo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class StudentApp {

	public static void main(String[] agrs) {

		ApplicationContext appCon = new ClassPathXmlApplicationContext("applicationContext.xml");

		StudentBean bean = (StudentBean) appCon.getBean("studentbean");

		bean.displayInfo();
	}
}
