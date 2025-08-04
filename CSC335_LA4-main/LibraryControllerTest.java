import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

class LibraryControllerTest {

    private LibraryController libraryController;

    @BeforeEach
    void setUp() {
        libraryController = new LibraryController();
    }

    @Test
    void testAddBookSuccess() {
        String title = "Effective Java";
        String author = "Joshua Bloch";
        Boolean read = true;
        int rating = 5;

        boolean result = libraryController.addBook(title, author, read, rating);
        
        assertTrue(result);
        // Verify that the book is added and can be retrieved
        assertEquals("Effective Java\n"
        		+ "	Author: Joshua Bloch\n"
        		+ "	Status: Read\n"
        		+ "	Rating (1-5): 5", 
                     libraryController.searchByTitle(title).trim());
    }

    @Test
    void testAddBookInvalidTitle() {
        String title = "";
        String author = "Unknown";
        Boolean read = false;
        int rating = 0;

        boolean result = libraryController.addBook(title, author, read, rating);
        
        assertFalse(result);
    }

    @Test
    void testAddBookByFileFileNotFound() {
        String filename = "nonexistentfile.txt";
        
        String result = libraryController.addBookByFile(filename);
        
        assertEquals("File not found \nBooks not added. Please try again", result);
    }
    
    @Test
	void testAddBookByFileBadFormat() {
		String filename = "badBooks.txt";

		String result = libraryController.addBookByFile(filename);

		assertEquals("Invalid line format: Naughty Boy - Kory Smith", result);
	}
    
    @Test
	void testAddDuplicateBook() {
		String title = "Effective Java";
		String author = "Joshua Bloch";
		libraryController.addBook(title, author, false, 0);

		Boolean result = libraryController.addBook(title, author, false, 0);

		assertFalse(result);
	}

    @Test
    void testSetToReadSuccess() {
        String title = "Clean Code";
        String author = "Robert C. Martin";
        libraryController.addBook(title, author, false, 0);

        Boolean result = libraryController.setToRead(title);
        
        assertTrue(result);
        // Verify the book is now marked as read
        assertTrue(libraryController.setToRead(title));
    }

    @Test
    void testSetToReadBookNotFound() {
        String title = "Nonexistent Book";

        Boolean result = libraryController.setToRead(title);
        
        assertFalse(result);
    }
    
    @Test
	void testSetToReadNullTitle() {

		Boolean result = libraryController.setToRead("");

		assertFalse(result);
	}

    @Test
    void testRateBookSuccess() {
        String title = "The Pragmatic Programmer";
        String author = "Andrew Hunt";
        libraryController.addBook(title, author, false, 0);

        Boolean result = libraryController.rateBook(title, 4);
        
//        "\n	 "
        
        assertTrue(result);
        // Check that the rating was updated
		assertEquals("The Pragmatic Programmer"
				+ "\n\tAuthor: Andrew Hunt\n"
				+ "	Status: Unread\n"
				+ "	Rating (1-5): 4", libraryController.searchByTitle(title).trim());
    }

    @Test
    void testRateBookInvalidRating() {
        String title = "The Pragmatic Programmer";
        int invalidRating = 6; // Out of range rating

        Boolean result = libraryController.rateBook(title, invalidRating);
        
        assertFalse(result);
    }
    
    @Test
	void testRateBookBookNotFound() {
		String title = "Nonexistent Book";
		int rating = 5;

		Boolean result = libraryController.rateBook(title, rating);

		assertFalse(result);
	}
    
    @Test
	void testAddBookByFileSuccess() {
		String filename = "books.txt";

		String result = libraryController.addBookByFile(filename);

		assertEquals("Book successfully added", result);
	}
    
    @Test
	void testAddBookByFileFailure() {
		String filename = "nonexistentfile.txt";

		String result = libraryController.addBookByFile(filename);

		assertEquals("File not found \nBooks not added. Please try again", result);
	}
    
    @Test
    void testgetSuggestionFailure() {
		String filename = "nonexistentfile.txt";

		libraryController.addBookByFile(filename);

		String result = libraryController.getSuggestion();
		
		assertEquals("No unread books", result);
    }
    
    @Test
    void testgetSuggestionSuccess() {
  
    	// Add books to library
    	libraryController.addBook("Effective Java", "Joshua Bloch", false, 5);
    	
    	String result = libraryController.getSuggestion();
    	
		assertEquals(
				"Effective Java\n"
				+ "	Author: Joshua Bloch\n"
				+ "	Status: Unread\n"
				+ "	Rating (1-5): 5",
				result.trim());
    }
    
    @Test
    void testGetAllReadBooks() {
    	libraryController.addBook("Effective Java", "Joshua Bloch", true, 5);
        libraryController.addBook("Clean Code", "Robert C. Martin", false, 4);
        
        String readBooks = libraryController.getAllReadBooks();
        
        assertEquals("Effective Java\n"
        		+ "	Author: Joshua Bloch\n"
        		+ "	Status: Read\n"
        		+ "	Rating (1-5): 5", readBooks.trim());
    	
    }
    
    @Test
	void testGetAllUnreadBooks() {
		libraryController.addBook("Effective Java", "Joshua Bloch", true, 5);
		libraryController.addBook("Clean Code", "Robert C. Martin", false, 4);

		String unreadBooks = libraryController.getAllUnreadBooks();

		assertEquals(
				"Clean Code\n"
				+ "	Author: Robert C. Martin\n"
				+ "	Status: Unread\n"
				+ "	Rating (1-5): 4",
				unreadBooks.trim());

	}
    
    // Get alphabetically sorted by title list of all books in library

    @Test
    void getAllBooksByTitle() {
    	libraryController.addBook("Effective Java", "Joshua Bloch", true, 5);
    	libraryController.addBook("Clean Code", "Robert C. Martin", false, 4);
    	
    	String books = libraryController.getAllBooksByTitle();
    	
		assertEquals("Clean Code\n"
				+ "	Author: Robert C. Martin\n"
				+ "	Status: Unread\n"
				+ "	Rating (1-5): 4\n"
				+ "\n"
				+ "Effective Java\n"
				+ "	Author: Joshua Bloch\n"
				+ "	Status: Read\n"
				+ "	Rating (1-5): 5", books.trim());
    }

    
    @Test
    void getAllBooksByAuthor() {
    	libraryController.addBook("Effective Java", "Steven Smith", true, 5);
    	libraryController.addBook("Clean Code", "Kory Smith", false, 4);
    	
    	String books = libraryController.getAllBooksByAuthor();
    	
		assertEquals("Kory Smith\n"
				+ "	Title: Clean Code\n"
				+ "	Status: Unread\n"
				+ "	Rating (1-5): 4\n"
				+ "\n"
				+ "Steven Smith\n"
				+ "	Title: Effective Java\n"
				+ "	Status: Read\n"
				+ "	Rating (1-5): 5", books.trim());
    }
    
    @Test
    void searchbyTitle() {
    	libraryController.addBook("Effective Java", "Joshua Bloch", true, 5);
    	libraryController.addBook("Clean Code", "Robert C. Martin", false, 4);
    	
    	String books = libraryController.searchByTitle("Effective Java");
    	
    	assertEquals("Effective Java\n"
    			+ "	Author: Joshua Bloch\n"
    			+ "	Status: Read\n"
    			+ "	Rating (1-5): 5", books.trim());
    }
    
    @Test
    void searchByTitleNonExisting() {

    	String books = libraryController.searchByTitle("Clean Code");
    	
    	assertEquals("Book not found. Please try again.", books);
    	
    	
    }
    
    @Test
    void suggestRating0() {
    	libraryController.addBook("Effective Java", "Joshua Bloch", false, 0);
    	
    	String books = libraryController.getSuggestion();
    	
    	assertTrue(books.contains("Unrated"));
    }
    
    @Test
    void searchByTitleInvalid() {

    	String books = libraryController.searchByTitle("");
    	
    	assertEquals("Please enter a valid title", books);
    	
    	
    }
    
    @Test
    void searchByAuthor() {
    	libraryController.addBook("Effective Java", "Kory Smith", true, 5);
    	libraryController.addBook("Clean Code", "Kory Smith", false, 4);
    	
    	String books = libraryController.searchByAuthor("Kory Smith");
    	assertEquals("Kory Smith\n"
    			+ "	Title: Effective Java\n"
    			+ "	Status: Read\n"
    			+ "	Rating (1-5): 5\n"
    			+ "\n"
    			+ "Kory Smith\n"
    			+ "	Title: Clean Code\n"
    			+ "	Status: Unread\n"
    			+ "	Rating (1-5): 4", books.trim());
    	}
    
    @Test
	void searchByAuthorNonExisting() {

		String books = libraryController.searchByAuthor("Kory Smith");

		assertEquals("Book not found by author. Please try again.", books);

	}
    
    @Test
	void searchByAuthorInvalid() {

		String books = libraryController.searchByAuthor("");

		assertEquals("Please enter a valid author", books);

	}
    
    @Test
    void getAllBooksByAuthorUnrated() {
		libraryController.addBook("Effective Java", "Joshua Bloch", true, 5);
		libraryController.addBook("Clean Code", "Robert C. Martin", false, 0);

		String books = libraryController.searchByAuthor("Robert C. Martin");
    	
		assertTrue(books.contains("Unrated"));
    }
    
    @Test
	void searchByRating() {
		libraryController.addBook("Effective Java", "Joshua Bloch", true, 5);
		libraryController.addBook("Clean Code", "Robert C. Martin", false, 4);
		

		String books = libraryController.searchByRating(5);

		assertEquals(
				"Effective Java\n"
				+ "	Author: Joshua Bloch\n"
				+ "	Status: Read\n"
				+ "	Rating (1-5): 5",
				books.trim());
	}
    
    @Test
    void searchByRatingInvalid() {
		String books = libraryController.searchByRating(6);
		
		assertEquals("Please enter a valid integer rating between 1 and 5", books);
		
		books = libraryController.searchByRating(0);
		
		assertEquals("Please enter a valid integer rating between 1 and 5", books);

    }
    
    @Test
    void emptyLibrary() {
    	String books = libraryController.getAllBooksByAuthor();
    	assertEquals("No books in library", books);
    	
    	books = libraryController.getAllBooksByTitle();
    	assertEquals("No books in library", books);
    	
    	books = libraryController.getAllReadBooks();
    	assertEquals("No read books", books);
    	
    	books = libraryController.getAllUnreadBooks();
    	assertEquals("No unread books", books);
    	
    }
}

	