/*
 * Book.java
 * Authors: Steven George and Kory Smith
 * Describes a book object that contains a title and author
 * 
 * Maintaining Encapsulation:
 * Book class is immutable. After initializing book object, there are no setters for the 
 * string instance variables. There are getters but since we are returning a String,
 * the object is still immutable and well encapsulated.
 */
public final class Book {

    private String title;
    private String author;

    /**
     * Constructor: Create book object with given book and title.
     * @pre title != "" && title != null && author != "" && author != null
     * @param title String title 
     * @param author String author name 
     */
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    /**
     * Get title
     * @return String title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Get author
     * @return String author
     */
    public String getAuthor() {
        return author;
    }
}
