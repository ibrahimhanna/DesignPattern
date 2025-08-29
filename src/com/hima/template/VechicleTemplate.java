package com.hima.template;

public abstract class VechicleTemplate {

	public final void buildVechicle() {
		collectComponents();
		assembleComponents();
		installGreatBox();
		startVechicle();
		System.out.println("Vechicle is on");
	}

	private void startVechicle() {
		System.out.println("Engine is powered Up");
	}

	protected abstract void installGreatBox();

	protected abstract void assembleComponents();

	private void collectComponents() {
		// TODO Auto-generated method stub
		System.out.println("Bring rear and front light, tires, chairs");
	}


	
}
