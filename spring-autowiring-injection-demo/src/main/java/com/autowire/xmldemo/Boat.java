package com.autowire.xmldemo;

public class Boat {

	private String boatType;
	private int price;

	private Engine engine;

	public Boat(String boatType, int price, Engine engine) {
		super();
		this.boatType = boatType;
		this.price = price;
		this.engine = engine;
	}

	void displayBoatInfo() {
		System.out.println("Boat Type: " + boatType + "\n" + "Boat Price: " + price);
		engine.displayEngine();
	}
}
