
/*
 * ReadBooks.java
 * Authors: Steven George & Kory Smith
 * Purpose: This class is used to store the read and unread books.
 * It allows for adding books, moving books from unread to read, and suggesting a book to read.
 * stores the read and unread books in separate lists.
 * 
 * Maintaining encapsulation:
 * - All instance variables are private
 * - Copies of instance variables are returned
 * 
 */

import java.util.ArrayList;
import java.util.Random;

public class ReadBooks {

    private final ArrayList<Book> read;
    private final ArrayList<Book> unread;

    /*
     * Constructor: Initializes the read and unread lists with a capacity of 20
     */
    public ReadBooks() {
        this.read = new ArrayList<Book>(20);
        this.unread = new ArrayList<Book>(20);
    }


    /**
     * Add a new Book object to the unread list.
     * @param newBook Prexisting book object
     */
    public void addBook(Book book) {
        this.unread.add(book);
    }


    /**
     * Move a book from the unread list to the read list. Cannot undo this action.
     * Does nothing if book not found
     * @param book
     */
    public void setToRead(Book book) {
        if (this.unread.contains(book)) {
            this.unread.remove(book);
            if (!this.read.contains(book)) {
                this.read.add(book);
            }
        }

    }


    /**
     * Return a random book object from the unread list.
     * @return Book object. Null if no unread books
     */
    public Book suggestRead() {
        if (this.unread.size() == 0) {
            return null;
        }
        Random random = new Random();
        int index = random.nextInt(this.unread.size());
        return this.unread.get(index);
    }

    /**
     * Get all read books
     * @return ArrayList<Book> of all read book objects
     */
    public ArrayList<Book> getReadBooks() {
        ArrayList<Book> readCopy = new ArrayList<>(this.read);
        return readCopy;
    }


    /**
    * Get all unread books
    * @return ArrayList<Book> of all unread book objects
    */
    public ArrayList<Book> getUnreadBooks() {
        ArrayList<Book> unreadCopy = new ArrayList<>(this.unread);
        return unreadCopy;
    }

    /**
     * Check if book object is in read list
     * @param b Preexisting book object
     * @return true if read, false otherwise
     */
    public Boolean isBookRead(Book book) {
        return read.contains(book);
    }

}
