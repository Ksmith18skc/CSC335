/*
 * TitleFirstComparator.java
 * Authors: Steven George & Kory Smith
 * Purpose: Extends comparator class to allow the comparison of book objects by title. 
 * 
 * Maintaining encapsulation:
 * - Returns only an int. No reference types returned and books are immutable.
 */

import java.util.*;

public class TitleFirstComparator implements Comparator<Book> {

    /**
     * Required compare method. Compares by book title alphabetically.
     *
     * @param b1 - first book object
     * @param b2 - second book object
     * @return <0 if b1 title < b2 title, 0 if b1 title = b2 title, >0 if b1
     * title > b2 title
     *
     */
    public int compare(Book b1, Book b2) {
        String b1Title = b1.getTitle().toLowerCase();
        String b2Title = b2.getTitle().toLowerCase();
        return b1Title.compareTo(b2Title);
    }

}
