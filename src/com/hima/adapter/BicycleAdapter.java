package com.hima.adapter;

public class BicycleAdapter implements Vechicle {
private Bicycle bike;



	public BicycleAdapter(Bicycle bike) {
	this.bike = bike;
}

	@Override
	public void accelerate() {
		// TODO Auto-generated method stub
		this.bike.pedal();
	}

	@Override
	public void pushBreak() {
		// TODO Auto-generated method stub
		this.bike.stop();
	}

	@Override
	public void soundHome() {
		// TODO Auto-generated method stub
		this.bike.rengBell();
	}

}
