package com.hima.factory;

public class SandwichFactory {

	public static final int CHEESE_BURGER=1;
	public static final int CHECKEN_BURGER=2 ;
	
	public static Sandwich createSandwich(int sandwichId) {
		
		switch (sandwichId) {
		case CHEESE_BURGER: {
           return new CheesBurger();
		}
		
		case CHECKEN_BURGER: {
	           return new CheckenBurger();
			}
			
		default:
		  return null;
		}
		
	}
	
	
}
