package com.hyfacademy.util;

public class GradeUtils{

    public static final int MODULE_PASS_MARK = 55;
    public static final double TRACK_PASS_AVERAGE = 60.0;
    public static final int MODULE_COUNT = 5;
    public static final String[] MODULE_NAMES={
            "Java Basics",
            "Control Flow",
            "OOP Fundamentals",
            "Arrays & Collections",
            "Input & Output"
    };

    private GradeUtils(){} //nobody can create an object like new GradeUtils().

    public static double calculateAverage(int[] grades){
        int sum = 0;
        for (int grade: grades){
            sum += grade;
        }
        return (double) sum/grades.length; // means: convert sum to double, divide by grades.length, return the result as a double
    }

    public static boolean isPassing(double average){
        return average >= TRACK_PASS_AVERAGE;
    }

    public static boolean isModulePassing(int grade){
        return grade >= MODULE_PASS_MARK;
    }

    public static String getLetterGrade(double average){
        if (average >= 90) {
            return "A";
        } else if (average >= 80) {
            return "B";
        } else if (average >= 70) {
            return "C";
        } else if (average >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    public static String formatGrade(int grade){
        return String.format("%3d",grade);
    }

}