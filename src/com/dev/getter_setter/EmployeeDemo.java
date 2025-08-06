package com.dev.getter_setter;

import java.util.Scanner;

public class EmployeeDemo {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter empId: ");
		int empId = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter empName: ");
		String empName = sc.nextLine();
		
		System.out.print("Enter Salary: ");
		int salary = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Amount: ");
		int amount = Integer.parseInt(sc.nextLine());
		
		System.out.println("----------------------------");
		
		
		Employee scott = new Employee(empId, empName, salary);
		
		scott.setEmployeeSalary(scott.getEmployeeSalary() + amount);  //Java does not match based on variable names, it matches based on the value you pass in the method call.
		System.out.println(scott.getEmployeeSalary());
		System.out.println(scott);
		
		sc.close();
		
	}
}
