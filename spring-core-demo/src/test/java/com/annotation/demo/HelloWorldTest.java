package com.annotation.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringJUnitConfig(classes = AppConfig.class)
public class HelloWorldTest {

	@Autowired
	private HelloWorld helloworld;

	@Test
	public void testHelloWorldBeanCreation() {
		assertNotNull(helloworld);
	}

	@Test
	public void testHelloName() {
		assertEquals("Ashoka", helloworld.getName());
	}
}