package com.airtribe.learnTrack.service;

import java.util.ArrayList;
import java.util.List;

import com.airtribe.learnTrack.entity.Course;

public class CourseService {
	List<Course> courses = new ArrayList<>();
	
	public void addCourse(Course course) {
		courses.add(course);
		System.out.println("Course added");
	}
	
	public List<Course> getAllCourses() {
		return courses;
	}
}
