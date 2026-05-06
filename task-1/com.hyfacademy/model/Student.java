package com.hyfacademy.model;
	
import com.hyfacademy.util.GradeUtils;
public class Student {
	
	private String name;
	private String studentId;
	private int[]  grades;

	private static int totalStudents = 0;
        
	public Student() {
        	this("Unknown", "Unknown");
        }

	public Student(String name) {
		this(name,"Unknown");
	}
	public Student(String name, String  studentId) {
        	this.name = name;
		this.studentId = studentId;
		this.grades = new int[5];
		this.totalStudents++;
	}
	 public String getName()  { return name; }
   	 public String    getStudentId()   { return studentId; }
   	 public int[]  getGrades() { return grades; }
	 public void setGrade(int moduleIndex, int grade) {
    			if (moduleIndex < 0 || moduleIndex > 4 || grade < 0 || grade > 100) {
        		System.out.println("Invalid Input");
        		return;
    		}

    		this.grades[moduleIndex] = grade;
	}
	public static int getTotalStudents() {
		return totalStudents;
	}
	@Override
	public String toString() {
        double average = GradeUtils.calculateAverage(grades);
        String status = GradeUtils.isPassing(average) ? "PASS" : "FAIL";

        return String.format("[%s] %s — Avg: %.2f — %s",
                studentId,
                name,
                average,
                status);
	}
}
