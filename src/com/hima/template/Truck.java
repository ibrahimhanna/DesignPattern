package com.hima.template;

public class Truck  extends VechicleTemplate{

	@Override
	protected void installGreatBox() {
		System.out.println("installing 6 gearbox for trucks");	
	}

	@Override
	protected void assembleComponents() {
		System.out.println("Adding extra truck container");	
	}

}
