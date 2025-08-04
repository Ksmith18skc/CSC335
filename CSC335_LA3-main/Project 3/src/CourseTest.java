// CSC335: Large Assignment 3
// File: CoureTest.java
// Author: Kory Smith
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Collections;

class CourseTest { 

    @Test
    void testCourseInstantiation() {
        Course course = new Course("CSc 335", "Spring", "2024", 3);
        assertEquals("CSc 335", course.getCourseNum(), "Course number should match the provided value");
        assertEquals(3, course.getCreditHours(), "Credit hours should match the provided value");
        assertFalse(course.getIsCompleted(), "Course should initially be incomplete");
    }

    @Test
    void testGetCreditHours() {
        Course course = new Course("CSc 210", "Fall", "2024", 4);
        assertEquals(4, course.getCreditHours(), "Credit hours should be retrievable");
    }

    @Test
    void testSetCreditHours() { 
        Course course = new Course("CSc 210", "Fall", "2024", 3);
        course.setCreditHours(4); 
        assertEquals(4, course.getCreditHours(), "Credit hours should be updatable");
    }

    @Test
    void testSetToCompleted() {
        Course course = new Course("CSc 210", "Fall", "2024", 3);
        course.setToCompleted();
        assertTrue(course.getIsCompleted(), "Course should be marked as completed after calling setToCompleted");
    }

    @Test
    void testAddAssignment() {
        Course course = new Course("CSc 210", "Fall", "2024", 3);
        Assignment assignment = new Assignment("Homework 1", 100);
        course.addAssignment(assignment);
        assertEquals(1, course.getAssignments().size(), "Assignment should be added to the course");
    }

    @Test
    void testCalculatePercentageAndLetterGrade() {
        Course course = new Course("CSc 210", "Fall", "2024", 3);
        Assignment assignment1 = new Assignment("Homework 1", 100);
        assignment1.setPointsEarned(80);  // 80%
        Assignment assignment2 = new Assignment("Homework 2", 100);
        assignment2.setPointsEarned(90);  // 90%
        
        course.addAssignment(assignment1);
        course.addAssignment(assignment2);

        
        assertEquals(85.0, course.getPercentage(), "Percentage should be calculated as total points earned / total points possible");
        assertEquals('B', course.getLetterGrade(), "Letter grade should be determined by the percentage");
    }

    @Test
    void testSortByCourseNumber() {
        Course course1 = new Course("CSc 110", "Spring", "2023", 3);
        Course course2 = new Course("CSc 335", "Fall", "2024", 3);
        Course course3 = new Course("CSc 210", "Summer", "2023", 3);
        
        ArrayList<Course> courses = new ArrayList<>();
        courses.add(course2);
        courses.add(course3);
        courses.add(course1);
        
        Collections.sort(courses, new CourseNumberComparator());

        assertEquals("CSc 110", courses.get(0).getCourseNum(), "Courses should be sorted alphabetically by course number");
        assertEquals("CSc 210", courses.get(1).getCourseNum());
        assertEquals("CSc 335", courses.get(2).getCourseNum());
    }

    @Test
    void testSortChronologically() {
        Course course1 = new Course("CSc 335", "Spring", "2022", 3);
        Course course2 = new Course("CSc 210", "Fall", "2023", 3);
        Course course3 = new Course("CSc 110", "Spring", "2023", 3);
        
        ArrayList<Course> courses = new ArrayList<>();
        courses.add(course2);
        courses.add(course3);
        courses.add(course1);
        
        Collections.sort(courses, new CourseChronologicalComparator());

        
        assertEquals("CSc 335", courses.get(0).getCourseNum(), "Courses should be sorted by year and semester chronologically");
        assertEquals("CSc 110", courses.get(2).getCourseNum());
        assertEquals("CSc 210", courses.get(1).getCourseNum());
    }

    @Test
    void testInvalidSemester() {
        assertThrows(IllegalArgumentException.class, () -> new Course("CSc 335", "Winter", "2024", 3), "Semester must be Spring, Summer, or Fall");
    }

    @Test
    void testInvalidCreditHours() {
        assertThrows(IllegalArgumentException.class, () -> new Course("CSc 335", "Spring", "2024", -100), "Credit hours must be positive");
    }
    
    
    @Test
	void testInvalidSetCreditHours() {
		Course course = new Course("CSc 335", "Spring", "2024", 3);
		assertThrows(IllegalArgumentException.class, () -> course.setCreditHours(-100),"Credit hours must be positive");
	}

    @Test
    void testInvalidCourseNum() { 
        assertThrows(IllegalArgumentException.class, () -> new Course("", "Spring", "2024", 3), "Course number cannot be null or empty");
    }
}
