package com.dev.switchcase;

import java.util.Scanner;

public class Weather {

	public static void main(String []args) {
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter weather: ");
		String weather = sc.nextLine().toLowerCase();
		
		switch (weather) {
		
		case "sunny" -> System.out.println(" Wear sunglasses");
		case "rainy" -> {
			System.out.println(" Wear sunglasses");
			System.out.println(" carry an umbrella");
			}
		
					 
		default -> System.out.println("Inavlid input");
		
		}
		sc.close();
		
	}
	
}
