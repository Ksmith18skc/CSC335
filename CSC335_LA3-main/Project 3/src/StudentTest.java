// CSC335: Large Assignment 3
// File: StudentTest.java
// Author: Kory Smith

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;

class StudentTest {

    @Test 
    void testStudentInstantiation() {
        Calendar birthDate = Calendar.getInstance();
        birthDate.set(2000, Calendar.JANUARY, 15);
        Student student = new Student("John", "Doe", 22, birthDate.getTime(), "Senior");
        
        assertEquals("John", student.getFirstName(), "First name should match the provided value");
        assertEquals("Doe", student.getLastName(), "Last name should match the provided value");
        assertEquals(22, student.getAge(), "Age should match the provided value");
        assertEquals("Senior", student.getClassStanding(), "Class standing should match the provided value");
        assertEquals(birthDate.getTime(), student.getBirthDate().getTime(), "Birthdate should match the provided value");
    } 
    
    @Test 
    void testGetPreferredNameWhenNoneSet() {
        Calendar birthDate = Calendar.getInstance();
        birthDate.set(2000, Calendar.JANUARY, 15);
        Student student = new Student("Jane", "Doe", 21, birthDate.getTime(), "Junior");
        assertEquals("Jane",student.getPreferredName(), "Preferred name should be null if not set");
    }

    @Test
    void testSetPreferredName() {
        Calendar birthDate = Calendar.getInstance();
        birthDate.set(2000, Calendar.JANUARY, 15);
        Student student = new Student("Jane", "Doe", 21, birthDate.getTime(), "Junior");
        student.setPreferredName("JD");
        
        assertEquals("JD", student.getPreferredName(), "Preferred name should match the set value");
    }

    @Test 
    void testGetGpa() {
        Calendar birthDate = Calendar.getInstance();
        birthDate.set(2000, Calendar.JANUARY, 15);
        Student student = new Student("Sam", "Smith", 23, birthDate.getTime(), "Sophomore");
        
        student.addCourse(new Course("CSc 210", "Spring", "2022", 3));
        student.addCourse(new Course("CSc 335", "Fall", "2023", 3));
        
        student.getCourses().get(0).setToCompleted();
        student.getCourses().get(1).setToCompleted();
        
        assertEquals(4.0, student.getGpa(), "GPA should initially be 0 if no grades set");
    }
    
    @Test 
    void testGetGpaNoCourses() {
        Calendar birthDate = Calendar.getInstance();
        birthDate.set(2000, Calendar.JANUARY, 15);
        Student student = new Student("Sam", "Smith", 23, birthDate.getTime(), "Sophomore");
        
        assertEquals(0.0, student.getGpa(), "GPA should be 0 if no courses are added");
 }
    
    @Test
    void testGetGpaAllCompletedCourses() {
        Calendar birthDate = Calendar.getInstance();
        birthDate.set(2000, Calendar.JANUARY, 15);
        Student student = new Student("Sam", "Smith", 23, birthDate.getTime(), "Sophomore");
        
        // Add completed courses with different grades
        Course courseA = new Course("CSc 110", "Fall", "2021", 3);
        courseA.setToCompleted();
        courseA.addAssignment(new Assignment("Midterm", 100));
        courseA.getAssignments().get(0).setPointsEarned(90);  // Grade 'A'

        Course courseB = new Course("CSc 210", "Spring", "2022", 4);
        courseB.setToCompleted();
        courseB.addAssignment(new Assignment("Final", 100));
        courseB.getAssignments().get(0).setPointsEarned(80);  // Grade 'B'

        student.addCourse(courseA);
        student.addCourse(courseB);
 
        assertEquals(2.42, student.getGpa(), 0.01, "GPA should be calculated correctly for completed courses");
    }

    @Test
    void testGetGpaMixedCompletedAndOngoingCourses() {
        Calendar birthDate = Calendar.getInstance();
        birthDate.set(2000, Calendar.JANUARY, 15);
        Student student = new Student("Sam", "Smith", 23, birthDate.getTime(), "Sophomore");
        
        // Add completed and ongoing courses
        Course courseC = new Course("CSc 110", "Fall", "2021", 3);
        courseC.setToCompleted();
        courseC.addAssignment(new Assignment("Midterm", 100));
        courseC.getAssignments().get(0).setPointsEarned(70);  // Grade 'C'

        Course courseD = new Course("CSc 210", "Spring", "2022", 4); // Ongoing course, no grade
        student.addCourse(courseC);
        student.addCourse(courseD);

        assertEquals(1.0, student.getGpa(), "GPA should be calculated based only on completed courses");
    }

    @Test
    void testGetGpaLowGradesAndFailing() {
        Calendar birthDate = Calendar.getInstance();
        birthDate.set(2000, Calendar.JANUARY, 15);
        Student student = new Student("Sam", "Smith", 23, birthDate.getTime(), "Sophomore");
        
        // Add courses with low or failing grades
        Course courseE = new Course("CSc 101", "Fall", "2020", 3);
        courseE.setToCompleted();
        courseE.addAssignment(new Assignment("Exam", 100));
        courseE.getAssignments().get(0).setPointsEarned(50);  // Grade 'E'

        Course courseF = new Course("CSc 102", "Spring", "2021", 3);
        courseF.setToCompleted();
        courseF.addAssignment(new Assignment("Exam", 100));
        courseF.getAssignments().get(0).setPointsEarned(60);  // Grade 'D'

        student.addCourse(courseE);
        student.addCourse(courseF);

        assertEquals(0.0, student.getGpa(), "GPA should reflect low and failing grades correctly");
    }

    @Test
    void testGetGpaAllA() {
        Calendar birthDate = Calendar.getInstance();
        birthDate.set(2000, Calendar.JANUARY, 15);
        Student student = new Student("Sam", "Smith", 23, birthDate.getTime(), "Sophomore");
        
        // Add multiple courses all graded 'A'
        Course courseG = new Course("CSc 110", "Fall", "2021", 3);
        courseG.setToCompleted();
        courseG.addAssignment(new Assignment("Project", 100));
        courseG.getAssignments().get(0).setPointsEarned(95);  // Grade 'A'

        Course courseH = new Course("CSc 210", "Spring", "2022", 4);
        courseH.setToCompleted();
        courseH.addAssignment(new Assignment("Final", 100));
        courseH.getAssignments().get(0).setPointsEarned(93);  // Grade 'A'

        student.addCourse(courseG);
        student.addCourse(courseH);

        assertEquals(4.0, student.getGpa(), "GPA should be 4.0 when all completed courses have 'A' grades");
    }

    @Test
    void testAddCourseAndRetrieveCourses() {
        Calendar birthDate = Calendar.getInstance();
        birthDate.set(2001, Calendar.FEBRUARY, 20);
        Student student = new Student("Alice", "Johnson", 20, birthDate.getTime(), "Sophomore");
        
        Course course1 = new Course("CSc 110", "Fall", "2021", 3);
        Course course2 = new Course("CSc 335", "Spring", "2023", 4);
        
        student.addCourse(course1);
        student.addCourse(course2);
        
        assertEquals(2, student.getCourses().size(), "Student should have 2 courses added");
        assertTrue(student.getCourses().contains(course1), "Courses should be retrievable");
        assertTrue(student.getCourses().contains(course2), "Courses should be retrievable");

    }
    
    @Test
    void testGetcompletedcourses() {
		Calendar birthDate = Calendar.getInstance();
		birthDate.set(2001, Calendar.FEBRUARY, 20);
		Student student = new Student("Alice", "Johnson", 20, birthDate.getTime(), "Sophomore");

		Course course1 = new Course("CSc 110", "Fall", "2021", 3);
		Course course2 = new Course("CSc 335", "Spring", "2023", 4);

		student.addCourse(course1);
		student.addCourse(course2);

		course1.setToCompleted();
		course2.setToCompleted();

		assertEquals(2, student.getCompletedCourses().size(), "Student should have 2 completed courses");
		assertTrue(student.getCompletedCourses().contains(course1), "Completed courses should be retrievable");
		assertTrue(student.getCompletedCourses().contains(course2), "Completed courses should be retrievable");

    }
    
    @Test
    void testGetOngoingCourses() {
		Calendar birthDate = Calendar.getInstance();
		birthDate.set(2001, Calendar.FEBRUARY, 20);
		Student student = new Student("Alice", "Johnson", 20, birthDate.getTime(), "Sophomore");

		Course course1 = new Course("CSc 110", "Fall", "2021", 3);
		Course course2 = new Course("CSc 335", "Spring", "2023", 4);

		student.addCourse(course1);
		student.addCourse(course2);


		assertEquals(2, student.getOngoingCourses().size(), "Student should have 2 completed courses");
		assertTrue(student.getOngoingCourses().contains(course1), "Completed courses should be retrievable");
		assertTrue(student.getOngoingCourses().contains(course2), "Completed courses should be retrievable");

    }

    @Test
    void testGetCompletedAndCurrentCourses() {
        Calendar birthDate = Calendar.getInstance();
        birthDate.set(2000, Calendar.MARCH, 15);
        Student student = new Student("Bob", "Smith", 22, birthDate.getTime(), "Junior");
        
        Course course1 = new Course("CSc 110", "Spring", "2021", 3);
        Course course2 = new Course("CSc 210", "Fall", "2022", 3);
        course1.setToCompleted();
        
        student.addCourse(course1);
        student.addCourse(course2);
        
        List<Course> completedCourses = new ArrayList<>();
        List<Course> ongoingCourses = new ArrayList<>();
        for (Course c : student.getCourses()) {
            if (c.getIsCompleted()) completedCourses.add(c);
            else ongoingCourses.add(c);
        }
        
        assertEquals(1, completedCourses.size(), "Student should have 1 completed course");
        assertEquals(1, ongoingCourses.size(), "Student should have 1 ongoing course");
    }

    @Test
    void testSortStudentsAlphabetically() {
        Calendar birthDate1 = Calendar.getInstance();
        birthDate1.set(2002, Calendar.MARCH, 10);
        
        Calendar birthDate2 = Calendar.getInstance();
        birthDate2.set(2002, Calendar.JANUARY, 20);
        
        Calendar birthDate3 = Calendar.getInstance();
        birthDate3.set(2001, Calendar.JUNE, 5);
        
        Student student1 = new Student("Charlie", "Brown", 22, birthDate1.getTime(), "Senior");
        Student student2 = new Student("Charlie", "Adams", 22, birthDate2.getTime(), "Junior");
        Student student3 = new Student("Alice", "Brown", 23, birthDate3.getTime(), "Sophomore");
        
        List<Student> students = new ArrayList<>(Arrays.asList(student1, student2, student3));
        Collections.sort(students);
        
        assertEquals("Charlie", students.get(0).getFirstName(), "Students should be sorted alphabetically by last name, first name, then birthdate");
        assertEquals("Charlie", students.get(2).getFirstName());
    }

    @Test
    void testGetAssignmentsForSpecificCourse() {
        Calendar birthDate = Calendar.getInstance();
        birthDate.set(2001, Calendar.APRIL, 10);
        Student student = new Student("David", "Lee", 21, birthDate.getTime(), "Junior");
        
        Course course = new Course("CSc 110", "Fall", "2022", 3);
        Assignment assignment = new Assignment("Homework 1", 100);
        
        course.addAssignment(assignment);
        student.addCourse(course); 
        
        assertNotNull(student.getAssignments("CSc 110"), "Assignments should be retrievable for a specific course");
        assertEquals(1, student.getAssignments("CSc 110").size(), "Course should have 1 assignment");
    }
    

}
