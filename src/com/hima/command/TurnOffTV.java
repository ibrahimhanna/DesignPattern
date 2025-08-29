package com.hima.command;

public class TurnOffTV implements Command{
	private TV tv;

	public TurnOffTV(TV tv) {
	this.tv = tv;
}

	@Override
	public void execute() {
		// TODO Auto-generated method stub
		tv.turnOff();
	}
}
