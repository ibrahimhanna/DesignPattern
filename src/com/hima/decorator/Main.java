package com.hima.decorator;

// decorator when i want to add new features to basic sandwich


public class Main {
public static void main(String[] args) {
	Sandwich mysSandwich = new BasicSandwich();
	System.out.println(mysSandwich.getDescription() +" Cost: "+mysSandwich.getCost());
	
	
	Sandwich mysSandwichBeaf = new Beef(mysSandwich);
	System.out.println(mysSandwichBeaf.getDescription() +" Cost: "+mysSandwichBeaf.getCost());
	
}
}
