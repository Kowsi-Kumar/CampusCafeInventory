package com.airtribe.learnTrack.ui;

import com.airtribe.learnTrack.entity.Student;
import com.airtribe.learnTrack.entity.Course;
import com.airtribe.learnTrack.entity.Enrollment;
import com.airtribe.learnTrack.entity.EnrollmentStatus;
import com.airtribe.learnTrack.service.StudentService;
import com.airtribe.learnTrack.service.CourseService;
import com.airtribe.learnTrack.service.EnrollmentService;
import com.airtribe.learnTrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        boolean running = true;

        while (running) {

            try {

                System.out.println("\n===== LEARNTRACK =====");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Add Course");
                System.out.println("4. View Courses");
                System.out.println("5. Enroll Student");
                System.out.println("6. View Student Enrollments");
                System.out.println("0. Exit");

                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:

                        System.out.print("First Name: ");
                        String firstName = scanner.nextLine();

                        System.out.print("Last Name: ");
                        String lastName = scanner.nextLine();

                        System.out.print("Email: ");
                        String email = scanner.nextLine();

                        System.out.print("Batch: ");
                        String batch = scanner.nextLine();

                        Student student = new Student(
                                IdGenerator.getNextStudentId(),
                                firstName,
                                lastName,
                                email,
                                batch,
                                true
                        );

                        studentService.addStudent(student);

                        System.out.println("Student Added Successfully.");
                        break;

                    case 2:

                        System.out.println("\n--- Students ---");
                        if(studentService.getAllStudents().isEmpty()) {
							System.out.println("No students found.");
						}
                        for (Student s : studentService.getAllStudents()) {

                            System.out.println(
                                    "ID: " + s.getId() +
                                    ", Name: " + s.getName() +
                                    ", Batch: " + s.getBatch()
                            );
                        }

                        break;

                    case 3:

                        System.out.print("Course Name: ");
                        String courseName = scanner.nextLine();

                        System.out.print("Description: ");
                        String description = scanner.nextLine();

                        System.out.print("Duration (Weeks): ");
                        int weeks = Integer.parseInt(scanner.nextLine());

                        Course course = new Course(
                                IdGenerator.getNextCourseId(),
                                courseName,
                                description,
                                weeks,
                                true
                        );

                        courseService.addCourse(course);

                        System.out.println("Course Added Successfully.");
                        break;

                    case 4:

                        System.out.println("\n--- Courses ---");
                        if(courseService.getAllCourses().isEmpty()) {
                        	System.out.println("No Courses found ");
                        }

                        for (Course c : courseService.getAllCourses()) {

                            System.out.println(
                                    "ID: " + c.getId() +
                                    ", Course: " + c.getCourseName()
                            );
                        }

                        break;

                    case 5:

                        System.out.print("Student ID: ");
                        int studentId =
                                Integer.parseInt(scanner.nextLine());

                        System.out.print("Course ID: ");
                        int courseId =
                                Integer.parseInt(scanner.nextLine());

                        Enrollment enrollment =
                                new Enrollment(
                                        IdGenerator.getNextEnrollmentId(),
                                        studentId,
                                        courseId,
                                        LocalDate.now(),
                                        EnrollmentStatus.ACTIVE
                                );

                        enrollmentService.addEnrollment(enrollment);

                        System.out.println(
                                "Enrollment Successful.");
                        break;

                    case 6:

                        System.out.print("Enter Student ID: ");
                        int id =
                                Integer.parseInt(scanner.nextLine());

                        for (Enrollment e :
                                enrollmentService
                                        .getStudentEnrollments(id)) {

                            System.out.println(
                                    "Enrollment ID: "
                                            + e.getId()
                                            + " | Course ID: "
                                            + e.getCourseId()
                                            + " | Status: "
                                            + e.getStatus()
                            );
                        }

                        break;

                    case 0:

                        running = false;
                        System.out.println("Application Closed.");
                        break;

                    default:

                        System.out.println("Invalid Option");
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter valid numeric input.");
            } catch (Exception e) {

                System.out.println(e.getMessage());
            }
        }

        scanner.close();
    }
}