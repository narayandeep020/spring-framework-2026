package com.inheriting;

public class Staff {

	private int id;
	private String name;
	private Address address;

	public Staff() {
	}

	public Staff(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	public Staff(int id, String name, Address address) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
	}

	void show() {
		System.out.println(id + " " + name);
		System.out.println(address);
	}
}
