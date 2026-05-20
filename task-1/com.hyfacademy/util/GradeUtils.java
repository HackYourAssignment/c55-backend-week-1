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

	private GradeUtils() {}

	public static double calculateAverage(int[] grades) {
		if (grades == null || grades.length == 0) {
			return 0.0;
		}

		int sum = 0;
		int gradedCount = 0;

		for (int grade : grades) {
			if (grade > 0) {
				sum += grade;
				gradedCount++;
			}
		}

		if (gradedCount == 0) {
			return 0.0;
		}

		return (double) sum / gradedCount;
	}

	public static boolean isPassing(double average) {
		return average >= TRACK_PASS_AVERAGE;
	}

	public static boolean isModulePassing(int grade) {
		return grade >= MODULE_PASS_MARK;
	}

	public static String getLetterGrade(double average) {
		if (average >= 90.0) return "A";
		if (average >= 80.0) return "B";
		if (average >= 70.0) return "C";
		if (average >= 60.0) return "D";
		return "F";
	}

	public static String formatGrade(int grade) {
		return String.format("%3d", grade);
	}

	public static String getModuleName(int index) {
		if (index < 0 || index >= MODULE_NAMES.length) {
			return "Unknown Module";
		}
		return MODULE_NAMES[index];
	}
}
