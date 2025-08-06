package com.dev.factory_design_pattern;

public class Test {
	
	private Test(int x)
	{
		
	}

	public Test accept() 
	{
		
		Test t1 = new Test(5);
		return t1;
	}
	
}
