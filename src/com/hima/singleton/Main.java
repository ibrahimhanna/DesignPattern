package com.hima.singleton;

public class Main {

	
	public static void main(String [] args) {
		Single single = Single.getInstance();
		
		single.print();
		
		
		Single single2 = Single.getInstance();
		
		single2.print();
	}
	
	
}
