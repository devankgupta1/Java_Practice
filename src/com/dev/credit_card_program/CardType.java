package com.dev.credit_card_program;

public class CardType {

	private Customer customer;
	private String cardType;
	
	public CardType(Customer customer, String cardType) {
		super();
		this.customer = customer;
		this.cardType = cardType;
	}

	@Override
	public String toString() {
		return " The Customer '" + this.customer + "' Is Elligible For '" + this.cardType + " 'Card " ;
	}
	
	

}
