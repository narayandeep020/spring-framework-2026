package com.dependent_obj;

public class Employee {

	private int id;

	private String name;

	private Address address;

	private Customer customer;

	// 1 constructor
	public Employee() {
		super();
		System.out.println("Default Constructor");
	}

	// 2 constructor
	public Employee(int id) {
		super();
		this.id = id;
	}

	// 3 constructor
	public Employee(String name) {
		super();
		this.name = name;
	}

	// 4 constructor
	public Employee(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	public void showDetail() {
		System.out.println(id + " " + name);
	}

	// 5 constructor
	public Employee(int id, String name, Address address) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
	}

	public void displayAddress() {
		System.out.println(id + " " + name + " " + this.address);
	}

	// 6 constructor
	public Employee(Customer customer) {
		super();
		this.customer = customer;
	}

	public void displayCustomer() {
		System.out.println(this.customer);
	}
}
