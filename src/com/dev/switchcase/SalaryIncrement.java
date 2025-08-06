package com.dev.switchcase;

import java.util.Scanner;

public class SalaryIncrement {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Employee Grade: ");
		char grade = sc.next().toUpperCase().charAt(0);
		
		System.out.println("Enter Employee Salary: ");
		double salary = sc.nextDouble();
		
		
		String gradeInput = switch(grade) {
		
		case 'A' ->{
			
			double increment  = salary * 0.30;
			double newSalary = salary + increment;
			yield "Grade A New Salary " + newSalary;
		
			}
		
		case 'B' ->{
			
			double increment  = salary * 0.20;
			double newSalary = salary + increment;
			yield "Grade B New Salary " + newSalary;
			
			}
		
		case 'C' ->{
			
			double increment  = salary * 0.10;
			double newSalary = salary + increment;
			yield "Grade C New Salary " + newSalary;
			
			}
		case 'D' ->{
		
			double increment  = salary * 0.30;
			double newSalary = salary + increment;
			yield "Grade D New Salary " + newSalary;
			
			}
	
		
		default -> {
			yield "Invalid Grade";
		}
			
		};
		
		System.out.println(gradeInput);
		
		sc.close();
	}


}
