import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class BookTest {

    @Test
    void testConstructorAndGetters() {
        // Test with valid title and author
        Book book = new Book("life", "Kory Smith");

        assertEquals("life", book.getTitle(), "Title should match the provided title");
        assertEquals("Kory Smith", book.getAuthor(), "Author should match the provided author");
    }

    @Test
    void testImmutableFields() {
        // Create a Book object
        Book book = new Book("Clean Code", "Steven George");

        assertNotEquals("Different Title", book.getTitle(), "Title should remain unchanged");
        assertEquals("Steven George", book.getAuthor(), "Author should return steven");
        assertNotEquals("Different Author", book.getAuthor(), "Author should remain unchanged");
    }

    @Test
    void testPreconditions() {
        // Testing empty strings
        Book book = new Book("", "Some Author");
        assertEquals("", book.getTitle(), "Title should allow empty string since @pre enforces it");

        book = new Book("Some Title", "");
        assertEquals("", book.getAuthor(), "Author should allow empty string since @pre enforces it");
    }
}
