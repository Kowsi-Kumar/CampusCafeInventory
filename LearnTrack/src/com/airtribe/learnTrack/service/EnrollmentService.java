package com.airtribe.learnTrack.service;

import java.util.ArrayList;
import java.util.List;

import com.airtribe.learnTrack.entity.Enrollment;

public class EnrollmentService {
	List<Enrollment> enrollments = new ArrayList<>();
	
	public void addEnrollment(Enrollment enrollment) {
		enrollments.add(enrollment);
		System.out.println("Enrollment added");
	}
	
	public List<Enrollment> getStudentEnrollments(int studentId) {
		List<Enrollment> results = new ArrayList<>();
		for(Enrollment enrollment : enrollments) {
			if(enrollment.getStudentId() == studentId) {
				results.add(enrollment);
			}
		}
		
		return results;
	}
}
