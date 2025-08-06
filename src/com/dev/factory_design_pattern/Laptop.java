package com.dev.factory_design_pattern;

import java.util.Scanner;

public class Laptop {
	
	private double price;
	
	public Laptop(double price) {
		
		super();
		this.price = price;
	}
	
	public static Laptop getLaptopObject() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Price: ");
		Double price = Double.parseDouble(sc.nextLine());
		
		sc.close();
		
		return new Laptop(price);
		
	}
	
		
	public String toString() {
		return "Laptop [price=" + price + "]";
	}
	
	
		
}



