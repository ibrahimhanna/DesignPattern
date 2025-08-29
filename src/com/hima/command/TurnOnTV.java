package com.hima.command;

public class TurnOnTV implements Command{
private TV tv;

	public TurnOnTV(TV tv) {
	this.tv = tv;
}

	@Override
	public void execute() {
		// TODO Auto-generated method stub
		tv.turnOn();
	}

}
