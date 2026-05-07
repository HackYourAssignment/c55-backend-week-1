package com.hyfacademy.model;

import com.hyfacademy.util.GradeUtils;

public class Student{
    private String name;
    private String studentId;
    private int[] grades;

    private static int totalStudents =0 ;

    public Student(String name, String studentId){
        this.name = name;
        this.studentId = studentId;
        this.grades = new int[GradeUtils.MODULE_COUNT];
        totalStudents++;
    }

    public String getName() {
        return name;
    }

    public String getStudentId(){
        return studentId;
    }

    public int[] getGrades() {
        return grades;
    }

    public static int getTotalStudents() {
        return totalStudents;
    }

    public void setGrade(int moduleIndex, int grade) {
        if (moduleIndex < 0 || moduleIndex >= GradeUtils.MODULE_COUNT) {
            System.out.println("Error: Invalid module index. Must be between 0 and " + (GradeUtils.MODULE_COUNT - 1));
            return;
        }
        if (grade < 0 || grade > 100) {
            System.out.println("Error: Invalid grade. Grade must be between 0 and 100.");
            return;
        }
        grades[moduleIndex] = grade;
    }

    public String toString(){
        double average = GradeUtils.calculateAverage(grades);
        String status = GradeUtils.isPassing(average) ? "PASS":"FAIL";
        return String.format("[%s] %s — Avg: %.2f — %s", studentId, name, average, status);  //"[HYF-001] Alice — Avg: 72.40 — PASS"
    }


}