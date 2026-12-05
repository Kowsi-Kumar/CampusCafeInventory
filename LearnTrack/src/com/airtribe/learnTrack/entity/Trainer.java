package com.airtribe.learnTrack.entity;

public class Trainer extends Person{
	
	Trainer(int id, String firstName, String lastName, String email ){
		super(id, firstName, lastName, email);
		
	}
	
	public String getName() {
		return "Trainer" + super.getName();
	}

}
