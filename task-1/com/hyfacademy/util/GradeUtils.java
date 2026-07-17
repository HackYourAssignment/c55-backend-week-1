package com.hyfacademy.util;

public class GradeUtils {

    public static final int MODULE_PASS_MARK = 55;
    public static final double TRACK_PASS_AVERAGE = 60.0;
    public static final int MODULE_COUNT = 5;
    public static final String[] MODULE_NAMES = {
            "Java Basics",
            "Control Flow",
            "OOP Fundamentals",
            "Arrays & Collections",
            "Input & Output"
    };

    private GradeUtils() {
    }

    ;

    public static double calculateAverage(int[] grades) {
        int total = 0;
        for (int grade : grades) {
            total += grade;
        }
        return total / (double) grades.length;
    }

    public static boolean isPassing(double average) {
        return average >= TRACK_PASS_AVERAGE;
    }

    public static boolean isModulePassing(int grade) {
        return grade >= MODULE_PASS_MARK;
    }

    public static String getLetterGrade(double average) {
        int digitFormat = (int) average / 10;

        return switch (digitFormat) {
            case 10, 9 -> "A";
            case 8 -> "B";
            case 7 -> "C";
            case 6 -> "D";
            default -> "F";
        };
    }

    public static String formatGrade(int grade) {
        return String.format("%3d", grade);
    }

}