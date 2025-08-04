// CSC335: Large Assignment 3
// File: Student.java
// Author: Kory Smith

import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;

public class Student implements Comparable<Student> {
	private String firstName;
	private String lastName;
	private String preferredName;
	private int age;
	private Calendar birthDate = Calendar.getInstance();
	private String classStanding;
	private ArrayList<Course> courses = new ArrayList<Course>();
//	private double gpa; // Removed, GPA should be calculated not stored

	// constructor
	/**
	 * Constructs a Student with a specified first name, last name, age, birth date,
	 * and class standing.
	 * 
	 * @param firstName - the student's first name
	 * @param lastName  - the student's last name
	 * @param age       - the student's age
	 * @param birthDate - the student's birth date
	 * @param standing  - the student's class standing (e.g., freshman, sophomore)
	 * @pre firstName != null && lastName != null && age > 0 && birthDate != null &&
	 *      standing != null
	 * @throws IllegalArgumentException if firstName, lastName, birthDate, or
	 *                                  standing is null or empty, or if age <= 0
	 */
	public Student(String firstName, String lastName, int age, Date birthDate, String standing) {
		// validate input
		if (firstName == null || lastName == null || age <= 0 || birthDate == null || standing == null) {
			throw new IllegalArgumentException("Invalid input");
		}
		// check for empty fields
		if (firstName.isEmpty() || lastName.isEmpty() || standing.isEmpty()) {
			throw new IllegalArgumentException("Invalid input");
		}
		this.firstName = firstName;
		this.lastName = lastName;

		this.age = age;
		this.birthDate.setTime(birthDate);
		this.classStanding = standing;
	}

	// getters and setters

	/**
	 * Retrieves the student's class standing.
	 * 
	 * @return the student's class standing (e.g., freshman, sophomore)
	 */
	public String getClassStanding() { // NECESSARY??? // Used in testStudentInstantiation()
		return classStanding;
	}

	// Returns All students courses
	/**
	 * Retrieves a list of all courses taken by the student.
	 * 
	 * @return an unmodifiable list of all courses
	 */
	public List<Course> getCourses() { // A client should be able to retrieve a list of all student's courses
		return Collections.unmodifiableList(this.courses); // Changed to return an unmodifiable list to avoid escaping
															// reference
	}

	// returns all students completed courses
	/**
	 * Retrieves a list of all completed courses.
	 * 
	 * @return a list of completed courses
	 */
	public List<Course> getCompletedCourses() { // A client should be able to retrieve a list of all student's completed
												// courses
		List<Course> completedCourses = new ArrayList<Course>();
		for (Course course : courses) {
			if (course.getIsCompleted()) {
				completedCourses.add(course);
			}
		}
		return completedCourses;
	}

	// returns all students ongoing courses
	/**
	 * Retrieves a list of all ongoing (incomplete) courses.
	 * 
	 * @return a list of ongoing courses
	 */
	public List<Course> getOngoingCourses() { // A client should be able to retrieve a list of all student's ongoing
												// courses
		List<Course> ongoingCourses = new ArrayList<Course>();
		for (Course course : courses) {
			if (!course.getIsCompleted()) {
				ongoingCourses.add(course);
			}
		}
		return ongoingCourses;
	}

	/**
	 * Sets the student's preferred name.
	 * 
	 * @param preferredName - the student's preferred name
	 * @pre preferredName != null && !preferredName.isEmpty()
	 * @throws IllegalArgumentException if preferredName is null or empty
	 */
	public void setPreferredName(String preferredName) { // A client should be able to set a preferred name
		// validate input
		if (preferredName == null || preferredName.strip().isEmpty()) { // Added check for empty string and null
			throw new IllegalArgumentException("Invalid input");
		}

		this.preferredName = preferredName;
	}

	/**
	 * Retrieves the student's age.
	 * 
	 * @return the student's age
	 */
	public int getAge() { // A client should be able to retrieve student's age
		return this.age;
	}

	/**
	 * Retrieves the student's birth date.
	 * 
	 * @return a copy of the student's birth date to avoid reference escape
	 */
	public Calendar getBirthDate() { // // A client should be able to retrieve student's birth date
		return (Calendar) birthDate.clone(); // Changed to return a copy of the Calendar object to avoid escaping
												// reference
	}

	/**
	 * Retrieves the student's first name.
	 * 
	 * @return the student's first name
	 */
	public String getFirstName() { // A client should be able to retrieve student's first name
		return this.firstName;
	}

	/**
	 * Retrieves the student's last name.
	 * 
	 * @return the student's last name
	 */
	public String getLastName() { // A client should be able to retrieve student's last name
		return this.lastName;
	}

	/**
	 * Retrieves the student's preferred name, or first name if no preferred name is
	 * set.
	 * 
	 * @return the preferred name if set; otherwise, the first name
	 */
	public String getPreferredName() { // A client should be able to retrieve student's preferred name (if there is
										// one)

		if (this.preferredName == null) { // If no preferred name is set, return first name
			return this.firstName;
		}

		return this.preferredName;
	}

	/**
	 * Calculates and returns the student's GPA based on completed courses.
	 * 
	 * @return the student's GPA, or 0.0 if no courses are completed
	 */
	public double getGpa() { // A client should be able to retrieve student's GPA
		int totalCredits = 0;
		double totalPoints = 0.0;
		for (Course course : courses) {
			if (course.getIsCompleted()) {
				totalCredits += course.getCreditHours();
				char grade = course.getLetterGrade();
				if (grade == 'A') {
					totalPoints += course.getCreditHours() * 4.0;
				} else if (grade == 'B') {
					totalPoints += course.getCreditHours() * 3.0;
				} else if (grade == 'C') {
					totalPoints += course.getCreditHours() * 2.0;
				} else if (grade == 'D') {
					totalPoints += course.getCreditHours() * 1.0;
				} else
					totalPoints += course.getCreditHours() * 0.0;
			}
		}
		if (totalCredits == 0) { // Added check to avoid division by zero
			return 0.0;
		}
		return totalPoints / totalCredits;
	}

	// other methods

	/**
	 * Compares this student with another for ordering by last name, then first
	 * name, then birth date.
	 * 
	 * @param other - the other student to compare to
	 * @return a negative integer, zero, or a positive integer as this student is
	 *         less than, equal to, or greater than the specified student
	 */
	public int compareTo(Student other) {
//		int comp = this.age - other.getAge(); Removed as spec states to compare by name then birthdate
		int comp = 0;
		if (comp == 0)
			comp = this.lastName.compareTo(other.lastName);
		if (comp == 0)
			comp = this.firstName.compareTo(other.firstName);
		// compare birthDate
		if (comp == 0)
			comp = this.birthDate.compareTo(other.getBirthDate());
		return comp;
	}

	/**
	 * Retrieves all assignments for a specific course.
	 * 
	 * @param course - the course number for which to retrieve assignments
	 * @return a list of assignments for the specified course, or an empty list if
	 *         no matching course is found
	 */
	public ArrayList<Assignment> getAssignments(String course) {
		for (Course c : courses) {
			if (c.getCourseNum().equals(course))
				return new ArrayList<Assignment>(c.getAssignments()); // Changed to return a copy of a new ArrayList to
																		// avoid escaping reference
//            return c.getAssignments(); // Changed to return an unmodifiable list to avoid escaping reference
		}
		// return empty list
		return new ArrayList<Assignment>(); // Changed to return an empty ArrayList to avoid returning null
	}

	/**
	 * Adds a course to the student's course list.
	 * 
	 * @param c - the course to add
	 * @post the course is added to the student's list of courses
	 */
	public void addCourse(Course c) { // A client should be able to add a course
		this.courses.add(c);
	}
}
