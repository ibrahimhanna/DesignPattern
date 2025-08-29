package com.hima.template;

public class Main {

	  public static void main(String[] args) {
		VechicleTemplate car = new Car();		
		car.buildVechicle();
		
		System.out.println("--------------------------");
		
		VechicleTemplate truck = new Truck();
		truck.buildVechicle();
	}
     	
	
	
}
