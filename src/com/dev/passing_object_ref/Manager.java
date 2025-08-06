package com.dev.passing_object_ref;

public class Manager {

	int mangerId;
	String managerName;	
											 // int x = 10 		 Employee e1 = new Employee(107, "Dev");
	public Manager(Employee emp){			//  int y = x        Employee emp = e1;     passing a object reference
		
		this.mangerId = emp.employeeId;
		this.managerName = emp.employeeName;
		
	}

	@Override
	public String toString() {
		return "Manager [mangerId=" + mangerId + ", managerName=" + managerName + "]";
	}
		
}
