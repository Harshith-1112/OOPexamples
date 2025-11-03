package com.condegnan.oopexamples;

public class Person {
	
	// instance variable(fields).
	private String name;
	private int age;
	private double height;
	
	// Mutator Methods (setter)
	public void setName(String name){
	this.name=name;
	}
	// Accessor Methods (Getters)
	public String getName() {
		return name;
	}
	
	public void setAge(int age) {
		if(age>=0) {
			this.age=age;
		}else {
			System.out.println("Age cannot be negative");
		}
	}
	public int getAge() {
		return age;
	}
	
	public void setHeight(double height) {
		if(height>0) {
			this.height=height;
		}else {
			System.out.println("Height Must be posotive");
		}
	}
	public double getHeight() {
		return height;
	}
	// Operations Methods
	public void introduce() {
		System.out.println("Hello, My Name is : "+name+" i am "+age+" years old and "+height+" meters tall ");
	}
	public boolean isAdult() {
		return age>=18;
	}
	public void celebrateBirthday() {
		age++;
		System.out.println("Happy Birthday! "+name+" is now "+age+" years old ");
	}
	
	// static method :- belongings to class not to instances.
	public static String getSpeciesName() {
		return "Homo spanies";
	}
	
	//final method : cannot be over ridden by subclass.
	public final String getIdentification() {
		return name +" ,"+age+" Years Old ";
	}
}
