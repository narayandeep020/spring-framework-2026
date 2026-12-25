package com.setter.injection;

import com.inheriting.Address;

public class Employee {

	private int id;
	private String name;
	private String email;

	// Aggregation
	private Address address;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	void displayInfo() {
		System.out.println(id + " " + name + " " + email);
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	void displayInfoWithAddress() {
		System.out.println(id + " " + name + " " + email + " " + address);
	}
}
