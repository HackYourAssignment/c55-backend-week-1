package com.hyfacademy.service;
import com.hyfacademy.model.Student;
import java.util.Scanner;
import com.hyfacademy.util.GradeUtils;

public class GradeService{
	private static final int MAX_STUDENTS = 20;
	private Student[] students;
	private int studentCount;
	private static final Scanner scanner = new Scanner(System.in);
	public GradeService() {
        this.students = new Student[MAX_STUDENTS];
	this.studentCount = 0;
	}
	public void addStudent() {
		if (studentCount >= students.length) {
			System.out.println("Student list is full!");
			return;
		}
		System.out.print("Enter student name: ");
		String name = scanner.nextLine();
		if (name.isEmpty()) {
			System.out.println("Invalid name");
			return;
		}
		Student student = new Student(name, generateStudentId());
		students[studentCount++] = student;
		System.out.println("Added: " + student.getStudentId());
	}
	private String generateStudentId() {
		return String.format("HYF-%03d", studentCount + 1);
	}
	public void enterGrades() {
	       	if (studentCount == 0) {
			System.out.println("No students available.");
			return;
		}
		System.out.print("Enter student ID: ");
		String studentId = scanner.nextLine();
		Student student = findStudentById(studentId);
		if (student == null) {
			System.out.println("Student not found.");
			return;
		}
		int[] grades = student.getGrades();
	       for (int i = 0; i < 5; i++) {
		       System.out.print("Enter grade for " + GradeUtils.getModuleName(i) + ": ");
		       int grade = scanner.nextInt();
		       scanner.nextLine();
		       student.setGrade(i, grade);
	       }
	       System.out.println("Grades added for " + student.getName());
	}
	public void viewAllStudents() {
	       	if (studentCount == 0) {
			System.out.println("No students available.");
			return;
		}
		int passingCount = 0;
		int failingCount = 0;
		System.out.println("══════════════════════════════════════════════════════════════");
		System.out.printf("  %-10s %-20s %-10s %-7s %-7s%n", "ID", "NAME", "AVERAGE", "GRADE", "STATUS");
		System.out.println("══════════════════════════════════════════════════════════════");
		for (int i = 0; i < studentCount; i++) {
			Student s = students[i];

			double avg = GradeUtils.calculateAverage(s.getGrades());
			String letter = GradeUtils.getLetterGrade(avg);
			boolean isPass = GradeUtils.isPassing(avg);
			if (isPass) passingCount++;
			else failingCount++;
			
			System.out.printf(  "  %-10s %-20s %-10.2f %-7s %-7s%n",
    				s.getStudentId(),
    				s.getName(),
   		 		avg,
    				letter,
    				isPass ? "PASS" : "FAIL"
				);
		}
		System.out.println("══════════════════════════════════════════════════════════════");
		System.out.printf("  Total students: %d   Passing: %d   Failing: %d%n",studentCount, passingCount, failingCount);
		System.out.println("══════════════════════════════════════════════════════════════");
	}
	public void viewStudentReport(){
		if (studentCount == 0){
			System.out.println("No students available.");
			return;
		}
		System.out.print("Enter student ID: ");
		String studentId = scanner.nextLine();
		
		Student s =findStudentById(studentId);
		if(s == null) {
			System.out.println("Student not found");
			return;
		}
		int grades[] = s.getGrades();
		System.out.println("══════════════════════════════════════");
		System.out.println("  STUDENT REPORT");
		System.out.println("══════════════════════════════════════");
		System.out.printf("  ID      : %s%n", s.getStudentId());
		System.out.printf("  Name    : %s%n", s.getName());
		System.out.println("──────────────────────────────────────");
		System.out.println("  MODULE GRADES");
		System.out.println("──────────────────────────────────────");

		for(int i =0 ; i <5 ; i++) {
			int grade = grades[i];
			String moduleName = GradeUtils.getModuleName(i);
			boolean pass = GradeUtils.isModulePassing(grade);

			System.out.printf(
    				"  %-22s : %3d   %s%n",
    				moduleName,
    				grade,
   	 			pass ? "PASS" : "FAIL"
				);
		}
		System.out.println("──────────────────────────────────────");
		double avg = GradeUtils.calculateAverage(grades);
		String letter = GradeUtils.getLetterGrade(avg);
		boolean isPass = GradeUtils.isPassing(avg);

		    System.out.printf("  Average  : %6.2f%n", avg);
		    System.out.printf("  Grade    : %s%n", letter);
		    System.out.printf("  Status   : %s%n", isPass ? " PASS" : " FAIL");
		    System.out.println("══════════════════════════════════════");
	}
	private Student findStudentById(String id) {

		for (int i = 0; i < studentCount; i++) { 
			if (students[i].getStudentId().equalsIgnoreCase(id)) {
				return students[i];
			}
		}
		return null;
	}
	public void run() {
		String input;
		do {
			printMenu();
			System.out.print("Choose an option: ");
			input = scanner.nextLine().trim();
			switch (input) {
			       	case "1" -> addStudent();
				case "2" -> enterGrades();
				case "3" -> viewAllStudents();
				case "4" -> viewStudentReport();
				case "0" -> System.out.println("Goodbye!");
				default -> System.out.println("Invalid option.");
			}
			System.out.println();
		}
		while (!input.equals("0"));
	}
	private void printMenu() {
		System.out.println("══════════════════════════════");
    		System.out.println("  HYF Grade Management System");
   		System.out.println("══════════════════════════════");
   		System.out.println("  1. Add Student");
		System.out.println("  2. Enter Grades");
		System.out.println("  3. View All Students");
		System.out.println("  4. View Student Report");
		System.out.println("  0. Exit");
		System.out.println("══════════════════════════════");

	}
}
