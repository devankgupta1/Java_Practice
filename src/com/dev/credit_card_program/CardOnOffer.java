package com.dev.credit_card_program;

public class CardOnOffer {
	
	public static CardType getOfferdCard( Customer cust) {
		
		int creditPoints = cust.getCreditPoints();
		
		if(creditPoints >=100 && creditPoints <=500) {
			
		return new CardType(cust, "Silver");
		}
		
		else if(creditPoints >=501 && creditPoints <=1000) {
			
		return new CardType(cust, "Gold");
		}
		
		else if(creditPoints > 1000) {
			
		return new CardType(cust, "Platinum");
		}
		
		else {
			
			return new CardType(cust, "Emi");
		}
				
	}

}
