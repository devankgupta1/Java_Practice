package com.dev.passing_object_ref;

public class PassingObjectReference {

	public static void main(String[] args) {
		
		Employee e1 = new Employee( 107, "Dev");	// creating object of employee class
		
		Manager m1 = new Manager(e1);			// creating manager object     int x = 10 		 Employee e1 = new Employee(107, "Dev");
																		   //  int y = x         Employee emp = e1;
		
		System.out.println(e1.toString());
		System.out.println(m1.toString());
				
	}
}
