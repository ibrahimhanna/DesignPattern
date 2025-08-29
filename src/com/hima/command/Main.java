package com.hima.command;

public class Main {
	
	final static int TVSlot=0;

public static void main(String[] args) {
	RemoteControll remoteControll =new  RemoteControll();
	
	TV tv = new TV();
	
	TurnOnTV turnOnTV = new TurnOnTV(tv);
	TurnOffTV turnOffTV = new TurnOffTV(tv);
	
	remoteControll.addCommand(TVSlot, turnOnTV, turnOffTV);
	
	remoteControll.onButtonPressed(TVSlot);
	remoteControll.offButtonPressed(TVSlot);
}
}
