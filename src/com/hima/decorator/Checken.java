package com.hima.decorator;

public class Checken extends SandwichDecorator{

	public Checken(Sandwich sandwich) {
		super(sandwich);
		
	}

	@Override
	public double getCost() {
		// TODO Auto-generated method stub
		return super.getCost()+2;
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return super.getDescription()+" , checken";
	}

}
