package com.hyfacademy.model;


import com.hyfacademy.util.GradeUtils;

public class Student {
    private static int totalStudents = 0;
    private String name;
    private String studentId;
    private int[] grades;


    public Student(String name, String studentId) {
        this.name = name;
        this.studentId = studentId;
        this.grades = new int[]{0, 0, 0, 0, 0};
        totalStudents++;
    }

    public static int getTotalStudents() {
        return totalStudents;
    }

    public String getName() {
        return name;
    }

    public String getStudentId() {
        return studentId;
    }

    public int[] getGrades() {
        return grades;
    }

    public double getAverage() {
        return GradeUtils.calculateAverage(grades);
    }

    public String getStatus() {
        return GradeUtils.isPassing(getAverage()) ? "PASS" : "FAIL";
    }

    public void setGrade(int moduleIndex, int grade) {
        if (moduleIndex < 0 || moduleIndex > 4) {
            System.out.println("Module index must be between 0 and 4");
            return;
        }
        if (grade < 0 || grade > 100) {
            System.out.println("Grade must be between 0 and 100");
            return;
        }
        grades[moduleIndex] = grade;
    }

    @Override
    public String toString() {

        return String.format("[%s] %s — Avg: %.2f — %s", studentId, name, getAverage(), getStatus());
    }


}