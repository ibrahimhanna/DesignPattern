package com.hima.adapter;

public class Car implements Vechicle{

	@Override
	public void accelerate() {
		System.out.println("Car Starts Moving");
		
	}

	@Override
	public void pushBreak() {
		System.out.println("Car Stopped");
		
	}

	@Override
	public void soundHome() {
		System.out.println("Beeb Beeb ..");
		
	}

}
