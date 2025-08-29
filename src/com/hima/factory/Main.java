package com.hima.factory;

// factory pattern >>> i just send id and get sandwich 


public class Main {
	
public static void main(String[] args) {
	
	Sandwich sandwich = SandwichFactory.createSandwich(SandwichFactory.CHEESE_BURGER);
	
	sandwich.prepare();
}

}
