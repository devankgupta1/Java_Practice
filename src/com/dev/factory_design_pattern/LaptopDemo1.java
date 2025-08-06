package com.dev.factory_design_pattern;

public class LaptopDemo1 {

	public static void main(String[] args) {
		
		
		Laptop1 lap = new Laptop1(90000);
		System.out.println("Before Mod Price: " + lap.getPrice());
		
		accept(lap);
		System.out.println("After Mod Price: " + lap.getPrice());
	}
	
	public static void accept(Laptop1  laptop) {
		
		laptop.setPrice(95000);
		
	}	
	
}


