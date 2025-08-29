package com.hima.command;

public class RemoteControll {

	private Command[] onCommand;
	
	private Command[] offCommand;

	public RemoteControll() {
		onCommand = new Command[3];
		offCommand = new Command[3];
		}
	
	
	public void addCommand(int slot, Command onCommand,Command offCommand)
	{
		this.onCommand[slot] = onCommand;
		this.offCommand[slot] = offCommand;
	}
	
	
	public void onButtonPressed(int slot) {
		onCommand[slot].execute();
	}
	
public void offButtonPressed(int slot) {
	offCommand[slot].execute();
	}
}
