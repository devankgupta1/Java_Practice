package com.dev.getter_setter;

import java.util.Scanner;

public class ProductDemo {
	

	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		
			
		System.out.print("Enter productName: ");
		String productName = sc.nextLine();
		
		System.out.print("Enter productPrice: ");
		int productPrice = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter productName: ");
		String newProductName = sc.nextLine();
		
		System.out.print("Set new price: ");
		int setPrice = Integer.parseInt(sc.nextLine());
		System.out.println("----------------------------------------");
		
			
		
		Product p1 = new Product( productName, productPrice);
		
		p1.getProductName();
		p1.getProductPrice();
		
		p1.setProductName( p1.getProductName()+ newProductName);
		p1.setProductPrice( p1.getProductPrice() + setPrice);
		System.out.println(p1);
		
		sc.close();
		
	}
	
}
