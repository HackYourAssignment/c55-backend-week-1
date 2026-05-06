package com.hyfacademy.util;
public class GradeUtils {
	private static final int  MODULE_PASS_MARK = 55;
	private	static final double TRACK_PASS_AVERAGE = 60.0;
	private static final int MODULE_COUNT = 5;
	private static final String[]  MODULE_NAMES ={"Java Basics","Control Flow","OOP Fundamentals","Arrays & Collections","Input & Output" };
	private GradeUtils() {}
	public static String getModuleName(int index) {
		return MODULE_NAMES[index];
	}

	public static double  calculateAverage(int[] grades) {
		if (grades == null || grades.length == 0) {
			System.out.println("Grades array cannot be empty");
		}
		int sum = 0;
		for (int grade : grades) {
			sum += grade;
		}
		return (double)  sum/grades.length;
	}

	public static boolean isPassing(double average) {
	return average >= TRACK_PASS_AVERAGE;
	
	}
	public static boolean isModulePassing(int grade){
	return grade >=MODULE_PASS_MARK;
	}
	public static String getLetterGrade(double average) {
	       	if (average < 0 || average > 100) {
			System.out.println("Average must be between 0 and 100");
		}
		int bucket = (int) average / 10;
		return switch (bucket) {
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
