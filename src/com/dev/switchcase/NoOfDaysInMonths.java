package com.dev.switchcase;

public class NoOfDaysInMonths {

	String  month;
	
	public int  getMonth(String month) {
		
		return switch (month) {
		
		case "january", "march", "may", "july", "august", "octomber", "december" ->  31;
		
		 case "april", "june", "september", "november" -> {
           
             yield 30;
		 }
		 
	     case "february" -> {
  
             yield 28;
         }
		
		default -> {
			
			  System.out.println("⚠ Invalid month input");
			  yield -1;
		}
		};
		
		
	}
	
}
