import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

class ReadBooksTest {

    private ReadBooks readBooks;
    private Book book1;
    private Book book2;

    @BeforeEach
    void setUp() {
        readBooks = new ReadBooks();
        book1 = new Book("Life", "Kory Smith");
        book2 = new Book("Meditations", "Steven George");

        readBooks.addBook(book1);
        readBooks.addBook(book2);
    }

    @Test
    void testAddBook() {
        // Check that both books are added to the unread list
        ArrayList<Book> unreadBooks = readBooks.getUnreadBooks();
        assertEquals(2, unreadBooks.size(), "There should be two books in the unread list initially");
        assertTrue(unreadBooks.contains(book1), "Unread list should contain book1");
        assertTrue(unreadBooks.contains(book2), "Unread list should contain book2");
    }

    @Test
    void testSetToRead() {
        // Move book1 to read list
        readBooks.setToRead(book1);

        // Verify book1 is in the read list and not in the unread list
        assertTrue(readBooks.isBookRead(book1), "Book1 should be marked as read");
        assertFalse(readBooks.getUnreadBooks().contains(book1), "Book1 should not be in the unread list");
        assertTrue(readBooks.getReadBooks().contains(book1), "Book1 should be in the read list");

        // Verify book2 is still in the unread list
        assertFalse(readBooks.isBookRead(book2), "Book2 should still be unread");
        assertTrue(readBooks.getUnreadBooks().contains(book2), "Book2 should be in the unread list");
    }

    @Test
    void testSuggestRead() {
        // Suggest a book to read and ensure it's one of the unread books
        Book suggestedBook = readBooks.suggestRead();
        assertNotNull(suggestedBook, "Suggested book should not be null when there are unread books");
        assertTrue(readBooks.getUnreadBooks().contains(suggestedBook), "Suggested book should be in the unread list");

        // Clear unread list and test suggestion when no unread books remain
        readBooks.setToRead(book1);
        readBooks.setToRead(book2);
        assertNull(readBooks.suggestRead(), "Suggested book should be null when there are no unread books");
    }

    @Test
    void testGetReadBooks() {
        // Initially, the read list should be empty
        assertTrue(readBooks.getReadBooks().isEmpty(), "Read list should be empty initially");

        // Move a book to the read list and verify it appears there
        readBooks.setToRead(book1);
        ArrayList<Book> readBooksList = readBooks.getReadBooks();
        assertEquals(1, readBooksList.size(), "Read list should contain one book after moving book1 to read");
        assertTrue(readBooksList.contains(book1), "Read list should contain book1");
    }

    @Test
    void testGetUnreadBooks() {
        // Initially, the unread list should contain both books
        ArrayList<Book> unreadBooksList = readBooks.getUnreadBooks();
        assertEquals(2, unreadBooksList.size(), "Unread list should contain two books initially");

        // Move a book to the read list and verify it is removed from the unread list
        readBooks.setToRead(book1);
        unreadBooksList = readBooks.getUnreadBooks();
        assertEquals(1, unreadBooksList.size(), "Unread list should contain one book after moving book1 to read");
        assertFalse(unreadBooksList.contains(book1), "Unread list should not contain book1 after moving it to read");
        assertTrue(unreadBooksList.contains(book2), "Unread list should still contain book2");
    }

    @Test
    void testIsBookRead() {
        // Initially, both books should be unread
        assertFalse(readBooks.isBookRead(book1), "Book1 should be unread initially");
        assertFalse(readBooks.isBookRead(book2), "Book2 should be unread initially");

        // Move book1 to read list and verify read status
        readBooks.setToRead(book1);
        assertTrue(readBooks.isBookRead(book1), "Book1 should be marked as read after moving it to read list");
        assertFalse(readBooks.isBookRead(book2), "Book2 should still be unread");
    }
}
