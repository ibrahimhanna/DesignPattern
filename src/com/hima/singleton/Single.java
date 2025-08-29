package com.hima.singleton;


import java.util.Arrays;
import java.util.List;

public class Single {

	private List<String> list = Arrays.asList("1","2","3","4");
	private static Single instance;
	public static Single getInstance() {
		if(instance==null) {
			instance =  new Single();
			return instance;
		}
		return instance;
	}
	
	private Single() {
		System.out.println("object created");
		System.out.println(this.hashCode());
	}
	public void print() {
		list.forEach(System.out::println);
	}
	
	
}
