/*
 * AllBooks.java
 * Authors: Steven George & Kory Smith
 * Purpose: Store all books in the library. Provide access to all books list. Allow 
 * searching by title or author for books. Books cannot be removed. 
 * 
 * Maintaining encapsulation:
 * - books is a private ArrayList that is never returned. Any time it is needed
 * a copy is returned. Since books are immutable, it is acceptable to maintaing these
 * references inside the copy of books that is returned. 
 * - when adding a new book, it must be a book element and nothing is returned. 
 * - when searching for specific books, the actual book object is returned but books 
 * are immutable.
 */

import java.util.*;

public class AllBooks {

    private ArrayList<Book> books;

    /*
     * Constructor
     */
    public AllBooks() {
        this.books = new ArrayList<Book>(20);
    }

    /*
     * Return copy of all books ArrayList<Book>
     */
    public ArrayList<Book> getBooks() {
        ArrayList<Book> result = new ArrayList<Book>(books);
        return result;
    }

    /**
     * Add new book. Do nothing if book with same title or book object already exists in library
     * @param newBook - book object to be added to allBooks
     */
    public boolean addBook(Book newBook) {
        Book preExisting = this.getBookByTitle((newBook.getTitle()));
        if (preExisting == null && (!(books.contains(newBook)))) {
            this.books.add(newBook);
            return true;
        }
        return false;
    }

    /**
     * Search for a book object by its string title
     *
     * @pre title != null
     * @post book object with matching title or null value if not found
     *
     * @param title - String title of book to search for. Must be exact lower
     * case match
     * @return book object if found, null if not
     */
    public Book getBookByTitle(String title) {
        for (Book book : this.books) {
            if (book.getTitle().toLowerCase().equals(title.toLowerCase())) {
                return book;
            }
        }
        return null;

    }

    /**
     * Search for a book object or book objects by their string authors
     *
     * @pre author != null
     * @post returns matching books in ArrayList or null if none found
     *
     * @param author - String author of book to search for.
     * @return ArrayList<Book> containing all matching books. Null if none found
     */
    public ArrayList<Book> getBookByAuthor(String author) {
        // Establish list for found books 
        ArrayList<Book> results = new ArrayList<Book>();
        for (Book book : this.books) {
            // Check if book object contains exact author match
            if (book.getAuthor().toLowerCase().equals(author.toLowerCase())) {
                results.add(book);
            }
        }
        if (!(results.size() == 0)) {
            // If not empty list, return
            return results;
        }
        return null;

    }
}