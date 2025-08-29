package com.hima.decorator;

public class Beef extends SandwichDecorator{

	public Beef(Sandwich sandwich) {
		super(sandwich);
	}

	@Override
	public double getCost() {
		// TODO Auto-generated method stub
		return super.getCost() +5;
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return super.getDescription()+ " , beef";
	}
	
	
	

}
