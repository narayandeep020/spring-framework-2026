package com.dependent_obj;

public class Customer {

	private int custAge;
	
	private String custName;

	public Customer(int custAge, String custName) {
		super();
		this.custAge = custAge;
		this.custName = custName;
	}

	@Override
	public String toString() {
		return "Customer:[custAge=" + custAge + ", custName=" + custName + "]";
	}
}
