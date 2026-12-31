package com.autowire.xmldemo;

public class Engine {

	private String brand;
	private int modal;

	public Engine(String brand, int modal) {
		super();
		this.brand = brand;
		this.modal = modal;
	}

	public void displayEngine() {
		System.out.println("Brand: " + brand + "\n" + "Modal Version: " + modal);

	}

}
