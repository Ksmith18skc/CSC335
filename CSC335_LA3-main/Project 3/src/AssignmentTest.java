// CSC335: Large Assignment 3
// File: AssignmentTest.java
// Author: Kory Smith
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
 
class AssignmentTest {

    @Test
    void testAssignmentCreationWithNameAndPoints() {
        Assignment assignment = new Assignment("Test Assignment", 100.0);
        assertEquals("Test Assignment", assignment.getName(), "Name should match the provided name");
        assertEquals(100.0, assignment.getPointsPossible(), "Points possible should match the provided value");
    }

    @Test
    void testGetName() {
        Assignment assignment = new Assignment("Homework", 50.0);
        assertEquals("Homework", assignment.getName(), "Name should be retrievable");
    }

    @Test
    void testGetPointsPossible() {
        Assignment assignment = new Assignment("Exam", 75.0);
        assertEquals(75.0, assignment.getPointsPossible(), "Points possible should be retrievable");
    }
    
    @Test
    void testBadContructor() {
		assertThrows(IllegalArgumentException.class, () -> new Assignment(null, 100.0));
		assertThrows(IllegalArgumentException.class, () -> new Assignment("Test", -100.0));
    }
    
    @Test
	void testIlegalPointsEarned() {
		Assignment assignment = new Assignment("Project", 100.0);
		assertThrows(IllegalArgumentException.class, () -> assignment.setPointsEarned(-120.0));
    }

    @Test
    void testInitialPointsEarned() {
        Assignment assignment = new Assignment("Project", 100.0);
        assertThrows(IllegalStateException.class, () -> assignment.getPointsEarned());
        
    }

    @Test
    void testInitialGradedStatus() {
        Assignment assignment = new Assignment("Quiz", 20.0);
        assertFalse(assignment.getHasBeenGraded(), "Assignment should initially be ungraded");
    }

    @Test
    void testSetPointsEarnedAndGradedStatus() {
        Assignment assignment = new Assignment("Lab", 50.0);
        assignment.setPointsEarned(45.0);
        assertEquals(45.0, assignment.getPointsEarned(), "Points earned should be set correctly");
        assertTrue(assignment.getHasBeenGraded(), "Assignment should be marked as graded after setting points");
    }

    @Test
    void testPercentageCalculation() {
        Assignment assignment = new Assignment("Midterm", 100.0);
        assignment.setPointsEarned(85.0);
        assertEquals(85.0, assignment.getPercentage(), "Percentage should be calculated as points earned / points possible * 100");
    }

    @Test
    void testPointsEarnedCannotExceedPointsPossible() {
        Assignment assignment = new Assignment("Final", 100.0);
        assignment.setPointsEarned(150.0);
        assertEquals(150.0, assignment.getPointsEarned(), "Allow for extra credit");
    }
 
    
    @Test
    void testSetPointsEarnedZero() {
        Assignment assignment = new Assignment("Extra Credit", 20.0);
        assignment.setPointsEarned(0.0);
        assertEquals(0.0, assignment.getPointsEarned(), "Points earned should be set to zero without errors");
        assertTrue(assignment.getHasBeenGraded(), "Assignment should be marked as graded when points are set");
    }

    @Test
    void testPointsPossibleJustAboveZero() {
        Assignment assignment = new Assignment("Minimal Points", 0.1);
        assertEquals(0.1, assignment.getPointsPossible(), "Points possible should be accepted if just above zero");
    }
    @Test
    void testSetPointsEarnedEqualToPointsPossible() {
        Assignment assignment = new Assignment("Test Assignment", 100.0);
        assignment.setPointsEarned(100.0);
        assertEquals(100.0, assignment.getPointsEarned(), "Points earned should match points possible when equal");
        assertTrue(assignment.getHasBeenGraded(), "Assignment should be graded after setting points");
        assertEquals(100.0, assignment.getPercentage(), "Percentage should be 100% when points earned equals points possible");
    }

}
