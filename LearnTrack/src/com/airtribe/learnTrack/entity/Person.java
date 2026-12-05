package com.airtribe.learnTrack.entity;

public class Person {
	public int id;
	public String firstName; 
	public String lastName;
	public String  email;
	
	Person(int id, String firstName, String lastName, String email){
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
	}
	
	public int getId() {
		return id;
	}
	public String getName() {
		return firstName + " " + lastName;
	}
	
	public String getEmail() {
		return email;
	}
}
