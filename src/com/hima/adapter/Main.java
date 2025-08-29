package com.hima.adapter;

// use adapter when i want to use bikle methods as vechicale

public class Main {
public static void main(String[] args) {
	Vechicle car = new Car();
	useVechicle(car);
	
	Vechicle bike = new BicycleAdapter(new Bicycle());
	useVechicle(bike);
	
	
}

private static void useVechicle(Vechicle car) {
	car.accelerate();
	car.pushBreak();
	car.soundHome();
	System.out.println();
	
}
}
