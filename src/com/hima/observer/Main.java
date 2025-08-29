package com.hima.observer;


// when sudents follow lectures, when changes occur in lectures , so students should know the changes of lectures



public class Main {

	public static void main(String [] args) {
		
		Student malek = new Student("malek");
		Student mohammed = new Student("Mohhamed");
		Student rami = new Student("Rami");
		Student sami = new Student("Sami");
		
		
		Course java = new Course("Java");
		
		java.subscribe(malek);
		java.subscribe(mohammed);
		java.subscribe(rami);
		java.subscribe(sami);
		
		java.setAvailability(true);
		
		
	}
	
	
}
