package com.dev.switchcase;

import java.util.Scanner;


public class SwitchDemo{
	
	public static void main(String []args) {
		
		System.out.println("Enter color: ");
		Scanner sc = new Scanner(System.in);
		char color = sc.next().toUpperCase().charAt(0);
		
		switch (color) {
		
		case 'R'  -> System.out.println("Red");
		case 'G' -> System.out.println("Green");
		case 'B' -> System.out.println("Blue");
		case 'W' -> System.out.println("White");
		
		default -> System.out.println("Invalid color");
		
		}
		sc.close();
		
	}
}
