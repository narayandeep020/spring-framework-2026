package com.xmldemo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringJUnitConfig(locations = "classpath:applicationContext.xml")
class StudentBeanTest {

	@Autowired
	private StudentBean studentbean;

	@Test
	void testStudentBeanCreation() {
		assertNotNull(studentbean);
	}

	@Test
	void testStudentName() {
		assertEquals("Deep", studentbean.getName());
	}

}
