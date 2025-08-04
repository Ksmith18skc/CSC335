import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

class RatingsTest {

    private Ratings ratings;
    private Book book1;
    private Book book2;

    @BeforeEach
    void setUp() {
        ratings = new Ratings();
        book1 = new Book("Life", "Kory Smith");
        book2 = new Book("Meditations", "Steven George");

        ratings.addBook(book1);
        ratings.addBook(book2);
    }

    @Test
    void testAddBook() {
        // Check that books are initialized with a rating of 0
        assertEquals(0, ratings.getRating(book1), "Initial rating should be 0 for book1");
        assertEquals(0, ratings.getRating(book2), "Initial rating should be 0 for book2");
    }

    @Test
    void testUpdateRate() {
        // Update ratings and verify
        ratings.updateRate(book1, 4);
        ratings.updateRate(book2, 5);

        assertEquals(4, ratings.getRating(book1), "Rating for book1 should be updated to 4");
        assertEquals(5, ratings.getRating(book2), "Rating for book2 should be updated to 5");
    }

    @Test
    void testGetRating() {
        // Check initial ratings
        assertEquals(0, ratings.getRating(book1), "Initial rating for book1 should be 0");
        assertEquals(0, ratings.getRating(book2), "Initial rating for book2 should be 0");

        // Update and check ratings
        ratings.updateRate(book1, 3);
        assertEquals(3, ratings.getRating(book1), "Rating for book1 should now be 3");
    }

    @Test
    void testSearchRate() {
        // Update ratings and search for books by rating
        ratings.updateRate(book1, 3);
        ratings.updateRate(book2, 3);

        ArrayList<Book> ratedThreeBooks = ratings.searchRate(3);
        assertEquals(2, ratedThreeBooks.size(), "There should be two books with a rating of 3");
        assertTrue(ratedThreeBooks.contains(book1), "Rated books should include book1");
        assertTrue(ratedThreeBooks.contains(book2), "Rated books should include book2");

        // Test for a rating with no books
        ArrayList<Book> ratedFiveBooks = ratings.searchRate(5);
        assertTrue(ratedFiveBooks.isEmpty(), "No books should have a rating of 5");
    }
}
