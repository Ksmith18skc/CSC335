/*
 * AuthorFirstComparator.java
 * Authors: Steven George & Kory Smith
 * Purpose: Extends comparator class to allow the comparison of book objects by author. 
 * 
 * Maintaining encapsulation:
 * - Returns only an int. No reference types returned and books are immutable.
 */

import java.util.*;

public class AuthorFirstComparator implements Comparator<Book> {

    /**
     * Required compare method. Compares by book author alphabetically.
     *
     * @param b1 - first book object
     * @param b2 - second book object
     * @return <0 if b1 author < b2 author, 0 if b1 author = b2 author, >0 if b1
     * author > b2 author
     *
     */
    public int compare(Book b1, Book b2) {
        String b1Author = b1.getAuthor().toLowerCase();
        String b2Author = b2.getAuthor().toLowerCase();
        return b1Author.compareTo(b2Author);
    }

}
