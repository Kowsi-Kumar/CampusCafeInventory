package com.airtribe.learnTrack.entity;

public class Student extends Person {
	public int id;
	public String firstName; 
	public String lastName;
	public String  email;
	public String batch;
	public boolean  active;
	
	public Student(int id, String firstName, String lastName, String email, String batch, boolean active){
		super(id, firstName, lastName, email);
		this.batch = batch;
		this.active = active;
	}
	
	Student(int id, String firstName, String lastName, String email, String batch){
		super(id, firstName, lastName, "Not Provided");
		this.batch = batch;
		this.active = true;
	}
	
	public String getName() {
		return "Student" + super.getName();
	}
	
	
	public String getEmail() {
		return email;
	}
	public String getBatch() {
		return batch;
	}
	
	public void setBatch(String batch) {
		this.batch = batch;
	}
	
	public boolean isActive() {
		return active;
	}
	
	public void setActive(boolean active) {
		this.active = active;
	}
}
