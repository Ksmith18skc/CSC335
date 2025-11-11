# CSC335 - Object-Oriented Programming and Design

This repository contains coursework and projects from **CSC335: Object-Oriented Programming and Design** (Fall 2024). The course focuses on advanced object-oriented programming concepts, software design principles, and practical application development using Java.

## 📚 Course Overview

CSC335 covers fundamental and advanced topics in object-oriented programming and software design, including:
- Object-oriented design principles and patterns
- Model-View-Controller (MVC) architecture
- Data structures and algorithms
- Unit testing and test-driven development
- GUI development with Java Swing
- Software engineering best practices

## 📂 Repository Structure

This repository is organized into multiple assignments and a final project:

```
CSC335-Object-Oriented-Programming-and-Design/
├── CSC335_LA2-main/          # Large Assignment #2 - MyLibrary System
├── CSC335_LA3-main/          # Large Assignment #3 - Course Management
├── CSC335_LA4-main/          # Large Assignment #4 - MyLibrary GUI
└── csc335finalproject-main/  # Final Project - Scrabble Game
```

## 🎯 Projects

### Large Assignment #2 - MyLibrary System
**Location:** `CSC335_LA2-main/`

A command-line library management system that allows users to manage a personal book collection.

**Features:**
- Add and search books by title or author
- Track book ratings
- Maintain separate lists for all books and read books
- Custom comparators for sorting (Title-first and Author-first)
- Data persistence with file I/O

**Key Classes:**
- `MyLibrary.java` - Main entry point and user interface
- `LibraryController.java` - Business logic controller
- `Book.java` - Book model with title, author, and ratings
- `AllBooks.java` & `ReadBooks.java` - Book collection management
- `TitleFirstComparator.java` & `AuthorFirstComparator.java` - Custom sorting

### Large Assignment #3 - Course Management System
**Location:** `CSC335_LA3-main/Project 3/`

A system for managing academic courses and assignments with grade calculation functionality.

**Features:**
- Course information management (course number, semester, year, credit hours)
- Assignment tracking and grading
- GPA and letter grade calculations
- Multiple comparison options for course sorting
- Unit testing with JUnit

**Key Classes:**
- `Course.java` - Course model with assignments and grades
- `Assignment.java` - Individual assignment tracking
- `Student.java` - Student information management
- `CourseChronologicalComparator.java` & `CourseNumberComparator.java` - Course sorting
- Comprehensive test suites for all major classes

### Large Assignment #4 - MyLibrary GUI
**Location:** `CSC335_LA4-main/`

An enhanced version of the MyLibrary system with a graphical user interface.

**Features:**
- Full GUI implementation using Java Swing
- Visual book management interface
- All features from Large Assignment #2 with improved usability
- Comprehensive unit testing

**Key Classes:**
- `GUIView.java` - Graphical user interface
- Enhanced versions of LA2 classes with GUI integration
- Complete JUnit test suite

### Final Project - Scrabble Game
**Location:** `csc335finalproject-main/`

A fully functional implementation of the classic Scrabble board game with a graphical interface.

**Features:**
- Complete Scrabble game rules implementation
- Two-player gameplay
- Interactive drag-and-drop tile placement
- Dictionary validation for word legality
- Score calculation with letter and board multipliers
- Game state management (submit, discard, skip, clear, quit)

**Game Rules:**
1. Each player receives 7 random letter tiles
2. First word must incorporate the center tile (minimum 2 letters)
3. Submit button validates moves with dictionary lookup
4. Discard button allows tile exchange (locked when fewer than 7 tiles remain)
5. Skip button passes turn to other player
6. Clear button returns unsubmitted tiles to hand
7. Quit button allows game reset or exit

**Architecture:**
- **Model:** `ScrabbleModel.java` - Game logic and state management
- **View:** `guiView.java` - GUI components and rendering
- **Controller:** Game controller for event handling
- **Aggregates:** 
  - `Letter.java` & `LetterBag.java` - Letter tile management
  - `Player.java` - Player state and scores
  - `Trie.java` - Efficient dictionary lookup structure
  - `Move.java` - Move validation and processing

**Testing:**
- Comprehensive JUnit test suite covering model, aggregates, and controller
- Tests for horizontal and vertical word placement
- Dictionary validation tests

**Contributors:** Nathan Oswald, Kory Smith, Steven George, and Jay Whitney

## 🛠️ Technologies Used

- **Language:** Java
- **Build System:** Standard Java compilation
- **Testing Framework:** JUnit
- **GUI Framework:** Java Swing
- **IDE:** Eclipse/IntelliJ IDEA recommended
- **Version Control:** Git/GitHub

## 📋 Requirements

- Java Development Kit (JDK) 8 or higher
- Java Runtime Environment (JRE)
- JUnit for running tests (included in most IDEs)

## 🚀 Getting Started

### Running the Projects

**MyLibrary (LA2 - Command Line):**
```bash
cd CSC335_LA2-main
javac *.java
java MyLibrary
```

**Course Management (LA3):**
```bash
cd CSC335_LA3-main/Project\ 3/src
javac *.java
java ClientCourse
```

**MyLibrary GUI (LA4):**
```bash
cd CSC335_LA4-main
javac *.java
java GUIView
```

**Scrabble Game (Final Project):**
```bash
cd csc335finalproject-main/src
javac model/*.java view/*.java aggregates/*.java controller/*.java
java view.guiView
```

### Running Tests

Most projects include JUnit tests. To run tests in an IDE:
1. Import the project into your IDE (Eclipse, IntelliJ, etc.)
2. Navigate to the test classes
3. Right-click and select "Run as JUnit Test"

Alternatively, use command line with JUnit:
```bash
# Example for LA4
cd CSC335_LA4-main
javac -cp .:junit.jar *.java
java -cp .:junit.jar org.junit.runner.JUnitCore AllBooksTest
```

## 📄 Documentation

Each project directory contains:
- Individual README files with project-specific details
- UML diagrams showing class relationships
- Assignment specifications (PDF format)
- Source code with inline documentation

## 👥 Authors

- **Kory Smith** - Primary contributor
- **Steven George** - Collaborator (LA2, Final Project)
- **Nathan Oswald** - Collaborator (Final Project)
- **Jay Whitney** - Collaborator (Final Project)

## 📝 Course Information

- **Course:** CSC335 - Object-Oriented Programming and Design
- **Semester:** Fall 2024
- **Section:** 001

## 📖 Learning Outcomes

Through these projects, students demonstrate proficiency in:
- Designing and implementing object-oriented systems
- Applying design patterns and SOLID principles
- Building interactive GUI applications
- Writing comprehensive unit tests
- Managing complex software projects
- Collaborating on team-based development
- Creating maintainable and well-documented code

## ⚖️ License

This repository contains academic coursework. Please respect academic integrity policies if you are a current student.

---

*This repository showcases practical applications of object-oriented programming principles learned in CSC335, progressing from command-line applications to sophisticated GUI-based games.*
