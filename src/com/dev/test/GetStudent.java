package com.dev.test;

import java.util.Scanner;

public class GetStudent {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter ID: ");
		int id = Integer.parseInt(sc.nextLine());
		
		System.out.println("Enter Name: ");
		String name = sc.nextLine();
		
		System.out.println("Enter Age: ");
		int age = Integer.parseInt(sc.nextLine());
		
		Student dev = new Student(id, name, age);
		dev.display();
		
		sc.close();
		
	}
}
