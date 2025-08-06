package com.dev.credit_card_program;

public class Customer {
	
	private String cutomerName;
	private int creditPoints;
	
	public Customer(String cutomerName, int creditPoints) {
		super();
		this.cutomerName = cutomerName;
		this.creditPoints = creditPoints;
	}
	
	public int getCreditPoints(){
				
		return 	this.creditPoints;
	}
		
	public String getCutomerName() {
		return cutomerName;
	}

	@Override
	public String toString() {
		
		return this.cutomerName;	
	}

}
