package com.dependent_obj;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DependentObjDemo {

	public static void main(String[] args) {

		try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml")) {

			Employee emp1 = context.getBean("empBean1", Employee.class);

			Employee emp2 = context.getBean("empBean2", Employee.class);

			Employee emp3 = context.getBean("empBean3", Employee.class);

			Employee emp4 = context.getBean("empBean4", Employee.class);

			// Employee With Address
			Employee emp5 = context.getBean("empBean5", Employee.class);

			// Customer under the Employee class
			Employee emp6 = context.getBean("empBean6", Employee.class);

			emp1.showDetail();

			emp2.showDetail();

			emp3.showDetail();

			emp4.showDetail();

			emp5.displayAddress();

			emp6.displayCustomer();
		}
	}

}
