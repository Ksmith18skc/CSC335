

/*
 * Ratings.java
 * Authors: Steven George & Kory Smith
 * Purpose: This class is used to store the ratings of the books
 * Store each book object in a hashmap with the value as the rating and the key as the book object
 *
 * 
 * Maintaining encapsulation:
 * - Only calls methods from the Book class
 * - No internal data structures are returned. Only books or custom lists of books
 */


import java.util.ArrayList;
import java.util.HashMap;

public class Ratings {

    private HashMap<Book, Integer> ratings;

    /*
     * Constructor: Initializes the ratings hashmap with all books and a rating of 0
     */
    public Ratings() {
        this.ratings = new HashMap<>();
    }


    /**
     * Update the rating of an given book object. 
     * 
     * @pre rating >= 1 and rating <= 5. Book must already exist in library
     * @post Accurately update book rating
     * @param book book object to be updated
     * @param rating int value to change rating to
     */
    public void updateRate(Book book, int rating) {
        this.ratings.put(book, rating);
    }


     /**
      * Adds a book object to the list of rated books
      * @param book Book object that already exists in library
      */
    public void addBook(Book book) {
        this.ratings.put(book, 0);
    }


    /**
     * Get the rating of the given book
     * @pre Book exists in library
     * @post returns int rating.
     * @param book Existing book object
     * @return int rating of book. 0 if unrated. Else 1-5
     * 
     */
    public int getRating(Book book) {
        return this.ratings.get(book);
    }

    /**
     * Get an ArrayList of all book objects that fall under the given int rating
     * @param rating int value between 0 and 5 inclusive
     * @return ArrayList<Book> containing all elements with the given rating 
     */
    public ArrayList<Book> searchRate(int rating) {
        ArrayList<Book> found = new ArrayList<>();
        for (Book book : this.ratings.keySet()) {
            if (this.ratings.get(book) == rating) {
                found.add(book);
            }
        }
        return found;
    }
}
