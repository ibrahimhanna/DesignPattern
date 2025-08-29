package com.hima.observer;

import java.util.ArrayList;
import java.util.List;

public class Course implements Subject {

	private String name;
	private String availabilty;
	
	List<Observer> observerList ;
	
	public Course(String name) {
		this.name = name;
		observerList = new ArrayList<>();
	}
	@Override
	public void subscribe(Observer observer) {
		observerList.add(observer);
		
	}
	@Override
	public void unsubscribe(Observer observer) {
		observerList.remove(observer);
		
	}
	@Override
	public void notifyAllSubscribers() {
		for(Observer observer: observerList) {
			observer.update(availabilty);
		}
		
	}
	
	
	public void setAvailability(boolean available) {
		availabilty = this.name +" "+ (available? "is available":"not available");
		notifyAllSubscribers();
}
	
	
	
	
}
