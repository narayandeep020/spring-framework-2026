package com.annotation.demo;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {

	public static void main(String[] args) {

		try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class)) {

			// Get Bean from Spring Container
			HelloWorld hello = context.getBean(HelloWorld.class);

			hello.sayHello();
		}
	}

}
