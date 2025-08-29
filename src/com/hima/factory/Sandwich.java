package com.hima.factory;

public class Sandwich {

	private String name;
	private int colories;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getColories() {
		return colories;
	}
	public void setColories(int colories) {
		this.colories = colories;
	}
	
	public void prepare() {
		System.out.print(name + " is prepared with colories "+colories);
	}
	
	
}
