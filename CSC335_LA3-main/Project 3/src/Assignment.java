// CSC335: Large Assignment 3
// File: Assignment.java
// Author: Kory Smith

public class Assignment {
	private String name;
	private double pointsPossible;
	private double pointsEarned;
	private boolean graded = false;
//	private double percentage = 0.0;

	// constructor
	/**
	 * Constructs an Assignment with a specified name and total possible points.
	 * 
	 * @param name           - the name of the assignment
	 * @param pointsPossible - the maximum points possible for the assignment
	 * @pre name != null && !name.trim().isEmpty(), pointsPossible > 0
	 * @throws IllegalArgumentException if name is null or empty, or if
	 *                                  pointsPossible is less than or equal to 0
	 */
	public Assignment(String name, double pointsPossible) {
		// Added input validation to check that name is neither null nor empty
		if (name == null || name.trim().isEmpty()) {
			throw new IllegalArgumentException("Name cannot be null or empty");
		}
		// Added input validation to check that pointsPossible is greater than 0
		if (pointsPossible <= 0) {
			throw new IllegalArgumentException("Points possible must be greater than 0");
		}
		this.name = name;
		this.pointsPossible = pointsPossible;
	}

	// getters and setters

	/**
	 * Retrieves the name of the assignment.
	 * 
	 * @return the assignment name
	 */
	public String getName() { // A client should be able to retrieve the Assignment name
		return this.name;
	}

	/**
	 * Retrieves the total points possible for this assignment.
	 * 
	 * @return the total points possible
	 */
	public double getPointsPossible() { // A client should be able to retrieve the # of points possible
		return this.pointsPossible;
	}

	/**
	 * Retrieves the points earned by the student for this assignment.
	 * 
	 * @return the points earned
	 * @pre graded == true
	 * @throws IllegalStateException if the assignment has not been graded yet
	 */
	public double getPointsEarned() { // A client should be able to retrieve the # of points earned
		// Throw exception if pointsEarned is retrieved before grading
		if (!this.graded) {
			throw new IllegalStateException("Assignment has not been graded yet");
		}
		return this.pointsEarned;
	}

	/**
	 * Checks if the assignment has been graded.
	 * 
	 * @return true if the assignment has been graded, false otherwise
	 */
	public boolean getHasBeenGraded() { // A client should be able to retrieve whether or not the assignment has been
										// graded
		return this.graded;
	}

	/**
	 * Calculates and returns the percentage score for this assignment.
	 * 
	 * @return the percentage score for the assignment
	 * @pre graded == true
	 */
	public double getPercentage() {
		// changed to calculate percentage dynamically based on pointsEarned and
		// pointsPossible rather than storing it
		return this.pointsEarned / this.pointsPossible * 100.0; // A client should be able to retrieve the grade as a %
	}

	/**
	 * Sets the points earned by the student for this assignment and marks it as
	 * graded.
	 * 
	 * @param pointsEarned - the points earned for the assignment
	 * @pre pointsEarned >= 0
	 * @post graded == true
	 * @throws IllegalArgumentException if pointsEarned is less than 0
	 */
	public void setPointsEarned(double pointsEarned) { // A client should be able to set the # of points earned when
														// graded
		// Added input validation to check that pointsEarned is greater than or equal to
		// 0
		if (pointsEarned < 0) {
			throw new IllegalArgumentException("Points earned must be greater than or equal to 0");
		}
//		if(pointsEarned > pointsPossible) {
//			this.pointsEarned = this.pointsPossible; // Deleted input validation to check that pointsEarned is less than or equal to pointsPossible, allowing for extra credit possibilities
//		}
		this.pointsEarned = pointsEarned;
//		this.percentage = pointsEarned/pointsPossible*100.0; // Removed to ensure percentage is calculated dynamically rather than stored
		this.graded = true;
	}
}
