package com.dev.switchcase;

import java.util.Scanner;

// in this program in a taking age returning the age to and then assigning it to category and throw category  is returning the price;

public class MovieTicket {

		
		public static String getAgeCategory(int age) {
			
			if(age< 0){
				return "Invalid";
			}
			
			else if(age<= 2){
				return "INFANT";
			}
			
			else if(age<= 12){
				return "CHILD";
			}
			else if(age<= 19){
				return "TEEN";
			}
			else if(age<= 59){
				return "ADULT";
			}
			else {
				return "SENIOR";
			}
		}
		
		
		public static double getTicketPrice( String category ) {
		
		 return switch (category) {
		
		case "INFANT" -> 0.0;
		case "CHILD"  -> 8.0;
		case "TEEN"   -> 12.0;
		case "ADULT"  -> 15.0;
		case "SENIOR" -> 10.0;
		
		default -> -1.0;
		
		};
		
	}
		
		
		public static void main(String[] args) {
			
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter age: ");
	        int age = sc.nextInt();

	        String category = getAgeCategory(age);
	        double price = getTicketPrice(category);
			
		     if (price == -1.0) {
		            System.out.println("Invalid age input");
		        } else {
		            System.out.printf("Age: %d | Price: $%.2f | Category: %s%n", age, price, category);
		        }
			
		     sc.close();
		}
		
		
	}


		

		
	

