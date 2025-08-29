package com.hima.template;

public class Car extends VechicleTemplate {

	@Override
	protected void installGreatBox() {
		
		System.out.println("Installing 4 shifts gear box");
	}

	@Override
	protected void assembleComponents() {
	System.out.println("Adding Mirrors, windows , join thae apaerts on car body");	
	}

}
