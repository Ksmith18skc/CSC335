import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Collections;

class AuthorFirstComparatorTest {

    private AuthorFirstComparator comparator;
    private Book book1;
    private Book book2;
    private Book book3;

    @BeforeEach
    void setUp() {
        comparator = new AuthorFirstComparator();
        book1 = new Book("Life", "Kory Smith");
        book2 = new Book("Meditations", "Steven George");
        book3 = new Book("Effective Java", "Joshua Bloch");
    }

//    @Test
//    void testCompare() {
//        // Test alphabetic ordering
//        assertTrue(comparator.compare(book1, book2) < 0, "Book1 title should come before Book2 title");
//        assertTrue(comparator.compare(book2, book1) > 0, "Book2 title should come after Book1 title");
////        assertTrue(comparator.compare(book1, book1) == 0, "Book2 title should come after Book1 title");
//
//
//        // Test equal titles (should return 0)
//        Book book4 = new Book("Life", "Another Author");
//        assertEquals(0, comparator.compare(book1, book4), "Books with the same title should be considered equal");
//
//        // Test case insensitivity
//        Book book5 = new Book("life", "Lowercase Title");
//        assertEquals(0, comparator.compare(book1, book5), "Comparison should be case-insensitive");
//    }

    @Test
    void testSortingWithComparator() {
        // Create a list and sort it using the TitleFirstComparator
        ArrayList<Book> books = new ArrayList<>();
        books.add(book1);
        books.add(book2);
        books.add(book3);

        Collections.sort(books, comparator);

        // Verify the sorted order by title
        assertEquals(book3, books.get(0), "Effective Java 1st");
        assertEquals(book1, books.get(1), "Life 2nd");
        assertEquals(book2, books.get(2), "Meditations 3dr");
    }
}
