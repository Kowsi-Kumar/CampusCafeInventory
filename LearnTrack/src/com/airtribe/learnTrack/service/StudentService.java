package com.airtribe.learnTrack.service;

import java.util.ArrayList;

import com.airtribe.learnTrack.entity.Student;
import com.airtribe.learnTrack.exception.EntityNotFoundException;

public class StudentService {
	
	ArrayList<Student> students = new ArrayList<>();
	
	public void addStudent(Student student) {
		students.add(student);
		System.out.println("Student added");
	}
	public Student findId (int id) throws EntityNotFoundException {
		for(Student student : students) {
			if(student.getId() == id) {
				return student;
			}
		}
		
		throw new EntityNotFoundException("Student with id " + id + " not found");
		
	}
	public void removeStudent(int id) throws EntityNotFoundException{
		
		students.remove(findId(id));
		System.out.println("Student removed");
	}
	
	public void updateStudent(int studentId) throws EntityNotFoundException{
		Student student = findId(studentId);
		student.setActive(false);
		System.out.println("Student updated");
	}
	
	public ArrayList<Student> getAllStudents() {
		return students;
	}
}
