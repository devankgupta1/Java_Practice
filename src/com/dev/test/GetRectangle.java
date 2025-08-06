package com.dev.test;

import java.util.Scanner;

public class GetRectangle {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("------------------------------------------'");
		System.out.print("Enter Length: ");
		int length = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Width: ");
		int width = Integer.parseInt(sc.nextLine());
		
		Rectangle rect = new Rectangle(length, width);
		
		System.out.println("Area of Rectangle: " + rect.area());
		System.out.println("Perimeter of Rectangle: " + rect.perimeter());
		
		sc.close();
		
	}
}
