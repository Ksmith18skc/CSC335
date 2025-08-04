// CSC335: Large Assignment 3
// File: Course.java
// Author: Kory Smith

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Course { // Removed (implements Comparable<Course>)
//	private static int compareMethod;
	private String courseNum;
	private ArrayList<Assignment> assignments = new ArrayList<Assignment>();
	private String sem;
	private String year;
	private int creditHours;
	private boolean isCompleted = false;
//	private double percentage = 100.0; // This should be calculated not stored
//	private char letterGrade = 'A'; // This should be calculated not stored

	// constructor
	/**
	 * Constructs a Course with a specified course number, semester, year, and
	 * credit hours.
	 * 
	 * @param courseNum - the course number (e.g., CSc 335)
	 * @param sem       - the semester (Spring, Summer, or Fall)
	 * @param year      - the year in YYYY format
	 * @param credits   - the number of credit hours for the course
	 * @pre courseNum != null && !courseNum.isEmpty(), sem in {Spring, Summer,
	 *      Fall}, year.length() == 4, credits > 0
	 * @throws IllegalArgumentException if courseNum, year, or sem are invalid, or
	 *                                  if credits <= 0
	 */
	public Course(String courseNum, String sem, String year, int credits) {
		// Added input validation to check for null or empty strings for courseNum
		if (courseNum == null || courseNum.isEmpty())
			throw new IllegalArgumentException("Course number cannot be null or empty");
		// Added input validation to check for valid semester
		if (!sem.equals("Spring") && !sem.equals("Summer") && !sem.equals("Fall")) {
			throw new IllegalArgumentException("Semester must be Spring, Summer, or Fall");
		}
		// Added input validation to check for valid year
		if (year == null || year.isEmpty())
			throw new IllegalArgumentException("Year cannot be null or empty");
		// Extra year validation for format of YYYY
		if (year.length() != 4)
			throw new IllegalArgumentException("Year must be in the format YYYY");
		// Added input validation to check for positive credits
		if (credits <= 0)
			throw new IllegalArgumentException("Credit hours must be positive");

		this.courseNum = courseNum;
		this.sem = sem;
		this.year = year;
		this.creditHours = credits;
	}

	// getters and setters

	/**
	 * Retrieves the course number.
	 * 
	 * @return the course number
	 */
	public String getCourseNum() { // A client should be able to sort a list of courses by course #
		return this.courseNum;
	}
	
	/**
	 * Retrieves the semester.
	 * 
	 * @return the semester
	 */
	public String getSem() {
		return this.sem;
	}
	
	/**
	 * Retrieves the year.
	 * 
	 * @return the year
	 */
	public String getYear() {
		return this.year;
	}

	/**
	 * Retrieves a list of all assignments in this course.
	 * 
	 * @return a shallow copy of the assignments list
	 */
	public ArrayList<Assignment> getAssignments() {
		return new ArrayList<>(this.assignments); // modified to return shallow copy of assignments
	}

	/**
	 * Retrieves the number of credit hours for this course.
	 * 
	 * @return the number of credit hours
	 */
	public int getCreditHours() {
		return this.creditHours;
	}

	/**
	 * Sets the number of credit hours for this course.
	 * 
	 * @param credits - the number of credit hours
	 * @pre credits > 0
	 * @throws IllegalArgumentException if credits <= 0
	 */
	public void setCreditHours(int credits) {
		// validate input
		if (credits <= 0)
			throw new IllegalArgumentException("Credit hours must be positive");
		this.creditHours = credits;
	}

	/**
	 * Checks if the course has been completed.
	 * 
	 * @return true if the course is completed, false otherwise
	 */
	public boolean getIsCompleted() { // A client should be able to retrieve whether the course has been completed
		return this.isCompleted;
	}

	/**
	 * Calculates and returns the current grade as a percentage.
	 * 
	 * @return the percentage score for the course
	 * @post percentage is calculated based on completed assignments
	 */
	public double getPercentage() { // A client should be able to retrieve the current grade as a %
		double pointsPossible = 0.0;
		double pointsEarned = 0.0;
		for (Assignment assignment : assignments) {
			if (assignment.getHasBeenGraded()) {
				pointsPossible += assignment.getPointsPossible();
				pointsEarned += assignment.getPointsEarned();
			}
		}
		return pointsEarned / pointsPossible * 100.0;
	}

	// letterGrade should be calculated not stored
	/**
	 * Retrieves the current grade as a letter based on the percentage.
	 * 
	 * @return the letter grade (A, B, C, D, or E)
	 */
	public char getLetterGrade() { // A client should be able to retrieve the current grade as a letter
		double percentage = getPercentage(); // Calculate percentage dynamically
		if (percentage <= 60.0) {
			return 'E';
		} else if (percentage <= 70.0) {
			return 'D';
		} else if (percentage <= 80.0) {
			return 'C';
		} else if (percentage <= 90.0) {
			return 'B';
		} else {
			return 'A';
		}
	}

	// other methods

	/**
	 * Marks the course as completed.
	 * 
	 * @post isCompleted is set to true
	 */
	public void setToCompleted() { // A client should be able to indicate a course has been completed
		this.isCompleted = true;
	}



	/**
	 * Adds an assignment to the course.
	 * 
	 * @param a - the assignment to be added
	 * @post the assignment list includes the added assignment
	 */
	public void addAssignment(Assignment a) { // A client should be able to add an assignment to a course
		this.assignments.add(a);
	}
}
