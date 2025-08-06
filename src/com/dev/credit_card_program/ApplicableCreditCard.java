package com.dev.credit_card_program;

import java.util.Scanner;

public class ApplicableCreditCard {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Customer Name: ");
		String name = sc.nextLine();
		
		System.out.print("Enter Customer creditPoints: ");
		int creditPoints = Integer.parseInt(sc.nextLine());
		
		Customer c1 = new Customer(name, creditPoints);
		
		System.out.println( "Offered Card Is: "+ CardOnOffer.getOfferdCard(c1));
		
		sc.close();
	}
	
}
