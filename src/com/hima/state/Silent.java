package com.hima.state;

public class Silent implements MobileAlertState{

	@Override
	public void alert() {
		System.out.println("Mobile is silent");
	}

}
