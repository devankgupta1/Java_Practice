package com.dev.switchcase;

import java.util.Scanner;

public class Grade {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Grade: ");
		String grade = sc.next().toUpperCase();
		
		String feedBack =switch (grade) {
		
		case "A" -> {
			System.out.println(" Excellent");
			yield " Very Good !";
		}
		
		case "B" -> {
			System.out.println(" Good Job");
			yield " Keep Improving !";
		}
		
		default -> {
			System.out.println(" Invalid Grade");
			yield " No Nothing ";
		
		}
		
		
		};
		
		System.out.println(feedBack);
		sc.close();	
	}
}
