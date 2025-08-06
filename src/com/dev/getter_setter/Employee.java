package com.dev.getter_setter;

public class Employee {
	
	private int employeeId;
	private String employeeName;
	private double employeeSalary;
	
	public Employee(int employeeId, String employeeName, double employeeSalary) {
		super();
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.employeeSalary = employeeSalary;
	}

	public void setEmployeeSalary(double employeeSalary) {
				
		if(employeeSalary <= this.employeeSalary ) {
			
			System.err.println("Salary must be Postive ");
			System.exit(0);
		}
		
		this.employeeSalary = employeeSalary;
	}

	public double getEmployeeSalary() {
		return employeeSalary;
	}

	@Override
	public String toString() {
		return "Employee [employeeId=" + employeeId + ", employeeName=" + employeeName + ", employeeSalary="
				+ employeeSalary + "]";
	}
	
	
	
	

}
