package com.dev.test;

public class Student {

	
	private int id;
	private String name;
	private int age;
	
	
	public Student(int id, String name, int age) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
	}
	public void display() {
		
		System.out.println("-----------------------------");
		System.out.println("ID: " + this.id) ;
		System.out.println("Name:  " + this.name );
		System.out.println("Age: " + this.age );
		
	}
	
	
	
}
