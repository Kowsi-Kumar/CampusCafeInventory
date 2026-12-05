package com.airtribe.learnTrack.entity;

import java.time.LocalDate;

public class Enrollment {
	
	 public int id;
	 public int studentId;
	 public int courseId;
	 public LocalDate  enrollmentDate;
	 public EnrollmentStatus status;
	 
	 public Enrollment(int id, int studentId, int courseId, LocalDate enrollmentDate, EnrollmentStatus status){
		 this.id = id;
		 this.studentId = studentId;
		 this.courseId = courseId;
		 this.enrollmentDate = enrollmentDate;
		 this.status = status;
	 }
	 
	 public int getStudentId() {
			return studentId;
		}
	 public EnrollmentStatus getStatus() {
			return status;
		}
	 public void setStatus(EnrollmentStatus status) {
			this.status = status;
		}
	 public int getCourseId() {
			return courseId;
		}
	 public int getId() {
			return id;
		}
}
