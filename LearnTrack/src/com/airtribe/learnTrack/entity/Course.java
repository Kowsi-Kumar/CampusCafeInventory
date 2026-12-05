package com.airtribe.learnTrack.entity;

public class Course {
	public int id;
	public String courseName; 
	public String description;
	public int  durationInWeeks;
	public boolean  active;
	
	public Course(int id, String courseName, String description, int durationInWeeks, boolean active){
		this.id = id;
		this.courseName = courseName;
		this.description = description;
		this.durationInWeeks = durationInWeeks;
		this.active = active;
	}
	
	public int getId() {
		return id;
	}
	
	public String getCourseName() {
		return courseName;
	}
	
	public boolean isActive() {
		return active;
	}
	
	public void setActive(boolean active) {
		this.active = active;
	}
}
