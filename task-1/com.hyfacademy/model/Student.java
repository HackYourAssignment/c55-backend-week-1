package model;


import util.GradeUtils;

public class Student{
    private String name;
    private String studentId;
    private int[] grades;

    private static int totalStudents = 0;

    public Student(String name, String studentId){
        this.name = name;
        this.studentId = studentId;
        this.grades = new int[]{0, 0, 0, 0, 0};
        totalStudents ++;
    }

    public String getName(){
        return name;
    }

    public String getStudentId(){
        return studentId;
    }

    public int[] getGrades(){
        return grades;
    }

    public void setGrade(int moduleIndex, int grade){
        if(moduleIndex<0 || moduleIndex > 4){
            System.out.println("Module index must be between 0 and 4");
            return;
        }
        if(grade < 0 || grade > 100){
            System.out.println("Grade must be between 0 and 100");
            return;
        }
        grades[moduleIndex] = grade;
    }

    public static int getTotalStudents(){
        return totalStudents;
    }


    @Override
    public String toString(){
        double avg = GradeUtils.calculateAverage(grades);
        String status = GradeUtils.isPassing(avg) ? "PASS" : "FAIL";

        return String.format("[%s] %s — Avg: %.2f — %s", studentId, name, avg, status);
    }


}