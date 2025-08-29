package com.hima.state;

public class Main {
public static void main(String[] args) {
	MobileContext mobileContext = new MobileContext();
	mobileContext.alert();
	
	
	mobileContext.setState(new Silent());
	mobileContext.alert();
}
}
