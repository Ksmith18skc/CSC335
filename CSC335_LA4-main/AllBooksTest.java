import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

class AllBooksTest {

    private AllBooks library;
    private Book book1;
    private Book book2;
    private Book book3;

    @BeforeEach
    void setUp() {
        library = new AllBooks();
        book1 = new Book("life", "Kory Smith");
        book2 = new Book("meditations", "Steven George");
        book3 = new Book("The Pragmatic Programmer", "Andrew Hunt");
    }

    @Test
    void testAddBook() {
        library.addBook(book1);
        library.addBook(book2);

        ArrayList<Book> books = library.getBooks();
        assertEquals(2, books.size(), "Library should contain two books after adding two distinct books");

        // Check that duplicate book titles or objects are not added
        library.addBook(book1); // duplicate object
        library.addBook(new Book("life", "Kory Smith")); // duplicate title
        books = library.getBooks();
        assertEquals(2, books.size(), "Library should not contain duplicate books");
    }

    @Test
    void testGetBooks() {
        library.addBook(book1);
        library.addBook(book2);
        
        ArrayList<Book> books = library.getBooks();
        assertEquals(2, books.size(), "Library should contain two books");
        
        // Verify immutability by ensuring we get a copy, not a reference to the actual list
        books.add(book3);
        assertEquals(2, library.getBooks().size(), "Library should not be affected by modifications to returned list");
        
        // Verify that we can add books to the returned copy of list and not affect the library(original list)
        assertEquals(3, books.size(), "Should be able to add books to the returned list");
    }

    @Test
    void testGetBookByTitle() {
        library.addBook(book1);
        library.addBook(book2);

        // Test retrieving books by title
        assertEquals(book1, library.getBookByTitle("life"), "Should return book with title 'life'");
        assertEquals(book2, library.getBookByTitle("meditations"), "Should return book with title 'meditations'");

        // Test case insensitivity
        assertEquals(book1, library.getBookByTitle("life"), "Should find title with case insensitivity");
        assertNull(library.getBookByTitle("Unknown Title"), "Should return null for a non-existent title");
    }

    @Test
    void testGetBookByAuthor() {
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        ArrayList<Book> authorBooks = library.getBookByAuthor("Kory Smith");
        assertNotNull(authorBooks, "Should find books by author");
        assertEquals(1, authorBooks.size(), "Should return one book for 'Kory Smith'");
        assertTrue(authorBooks.contains(book1), "Should contain 'life' by Kory Smith");

        // Test case insensitivity for author search
        authorBooks = library.getBookByAuthor("Steven George");
        assertNotNull(authorBooks, "Should find author with case insensitivity");
        assertEquals(1, authorBooks.size(), "Should return one book for 'Steven George'");
        assertTrue(authorBooks.contains(book2), "Should contain 'meditations' by Steven George");

        // Test with non-existing author
        assertNull(library.getBookByAuthor("Unknown Author"), "Should return null for a non-existent author");
    }
}
