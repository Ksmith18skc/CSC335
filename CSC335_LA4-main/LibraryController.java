/*
 * LibraryController.java
 * Authors: Steven George & Kory Smith
 * Purpose: Controller class for the library program. Handles all operations
 * related to the library, including adding books, setting books as read,
 * rating books, and searching for books.
 * 
 * Notes:
 * Operations that return book info return strings upon failure. Operations where 
 * the user only needs confirmation of success return Booleans
 * 
 * Maintaining Encapsulation:
 * - Strings or Booleans are the only values returned
 * - Meets preconditions specified in model classes
 * - Books are handled but are immutable
 * - Only receives copies of data structures
 */


import java.util.*;


public class LibraryController {

    private AllBooks allBooks;
    private Ratings ratings;
    private ReadBooks readBooks;


    /*
    * Constructor
    */
    public LibraryController() {
        // Initialize all the required models
        allBooks = new AllBooks();
        ratings = new Ratings();
        readBooks = new ReadBooks();

    }

    /**
     * @post The given book is added to the library
     *
     * @param title - The String title of the book
     * @param author - The String author of the book
     * @param read - Boolean value where true means book has been read
     * @param rating - int rating value where 0 means unrated and 1-5 is valid rating
     *
     */
    public boolean addBook(String title, String author, Boolean read, int rating) {
        // check for empty strings
        if (title.trim().isEmpty() || title == null || author.trim().isEmpty() || author == null) {
            return false;
        }

        Book book = new Book(title, author);
        boolean added = allBooks.addBook(book);
        if (added){
            readBooks.addBook(book);
            ratings.addBook(book);
    
            if (read) {
                readBooks.setToRead(book);
            }
            if (rating != 0) {
                ratings.updateRate(book, rating);
            }
            return true;
        } else{
            return false;
        }

    }

    /**
     * Reads in books from a given String filename and adds them
     * all to the library as unrated and unread. Expect formate 
     * "title; author\n"
     * @param filename String filename to read.
     */
    public String addBookByFile(String filename) {
        try {
            // Read in a file using a scanner
            @SuppressWarnings("resource")
            Scanner scanner = new Scanner(new java.io.File(filename));
            scanner.nextLine(); // Skip the first descriptor line
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(";");
                if (parts.length >= 2) { // Input validation
                    String title = parts[0].trim();
                    String author = parts[1].trim();
                    this.addBook(title, author, false, 0);
                    
                } else {
                    //System.out.println("Invalid line format: " + line);
                    return "Invalid line format: " + line;

                }
            }
            scanner.close();
        } catch (java.io.FileNotFoundException e) {
            //System.out.println("File not found");
            //System.out.println("Books not added, please try again.");
            return "File not found \nBooks not added. Please try again";
        }
       // System.out.println("Books added successfully!");
       
        return "Book successfully added";

    }

    /**
     * Find a book by the given String title and mark as read
     * @param title String title of book to find and set to read
     * @return true if successful. False otherwise
     */
    public Boolean setToRead(String title) {
        if (title.trim().length() == 0 || title == null){ // False if invalid String book title
            return false;
        }
        Book b = allBooks.getBookByTitle(title);
        if (b == null) { // Return false if book does not exists
            return false;
        } else {
            readBooks.setToRead(b);
            return true;
        }

    }

    /**
     * Update the rating of a given book. Searches for book by title
     * @param title String title
     * @param rating int rating between 1 and 5 inclusive
     * @return true if rating updated. false if not
     */
    public Boolean rateBook(String title, int rating) {
        if (title == null || title.trim().length() == 0 || rating < 1 || rating > 5){ // Check for null or empty title
            return false;
        }
        Book b = allBooks.getBookByTitle(title); // Get book if valid title
        if (b == null) {
            // Check that book exists
            return false;
        } else {
            ratings.updateRate(b, rating);
            return true;
        }

    }

    /**
     * Search for book by string title
     * @param title String title
     * @return String version of book
     */
    public String searchByTitle(String title) {
        if (title.trim().length() == 0 || title == null){
            return "Please enter a valid title";
        }
        Book b = allBooks.getBookByTitle(title);
        if (b == null) {
            return "Book not found. Please try again.";
        }
        return this.bookToStringByTitle(b);
    }

    /**
     * Search for a list of books by author
     * @param author String author name to search for
     * @return String containing all books matching search parameters
     */
    public String searchByAuthor(String author) {
        if (author.trim().length() == 0 || author == null){
            return "Please enter a valid author";
        }
        ArrayList<Book> books = allBooks.getBookByAuthor(author);
        if (books == null) {
            return "Book not found by author. Please try again.";
        }
        return this.getBookListStringByAuthor(books);
    }

    /**
     * Search for all books of a given rating. 
     * @param rating int 1-5 rating
     * @return String containing all books matching search parameters
     */
    public String searchByRating(int rating) {
        if (rating < 1 || rating > 5){
            return "Please enter a valid integer rating between 1 and 5";
        }
        ArrayList<Book> results = ratings.searchRate(rating);
//        if (results == null) {
//            return "No books found.";
//        }
        return this.getBookListStringByTitle(results);
    }

    /**
     * Get alphabetically sorted by title list of all books in library
     * @return String list of books
     */
    public String getAllBooksByTitle() {
        ArrayList<Book> books = allBooks.getBooks();
        // check for empty list
        if (books.size() == 0) {
            return "No books in library";
        }
        Collections.sort(books, new TitleFirstComparator());
        return getBookListStringByTitle(books);
    }

    /**
     * Get alphabetically sorted by author list of all books in library
     * @return String list of books
     */
    public String getAllBooksByAuthor() {
        ArrayList<Book> books = allBooks.getBooks();
        // check for empty list
        if (books.size() == 0) {
            return "No books in library";
        }
        Collections.sort(books, new AuthorFirstComparator());
        return getBookListStringByAuthor(books);
    }

    /**
     * Get alphabetically sorted by title list of all read books in library
     * @return String list of books
     */
    public String getAllReadBooks() {
        ArrayList<Book> books = readBooks.getReadBooks();
        // check for empty list
        if (books.size() == 0) {
            return "No read books";
        }
        Collections.sort(books, new TitleFirstComparator());
        return getBookListStringByTitle(books);
    }

    /**
     * Get alphabetically sorted by title list of all read books in library
     * @return String list of books
     */
    public String getAllUnreadBooks() {
        ArrayList<Book> books = readBooks.getUnreadBooks();
        // check for empty list
        if (books.size() == 0) {
            return "No unread books";
        }
        Collections.sort(books, new TitleFirstComparator());
        return getBookListStringByTitle(books);
    }

    /**
     * Get random book in unread list of books
     * @return String version of unread book
     */
    public String getSuggestion() {
        // check for empty list
        Book b = readBooks.suggestRead();
        if (b == null) {
            return "No unread books";
        }
        return bookToStringByTitle(b);
    }

    /*
     * Convert book to a string organized by title first. Returns a string 
     * from the given book object
     */
    private String bookToStringByTitle(Book b) {
        // Declare book descriptor variables
        String title = b.getTitle();
        String author = b.getAuthor();
        String status;
        String rating;
        // Set variables depending on status
        if (readBooks.isBookRead(b)) {
            status = "Read";
        } else {
            status = "Unread";
        }
        int ratingVal = ratings.getRating(b);
        if (ratingVal == 0) {
            rating = "Unrated";
        } else {
            rating = Integer.toString(ratingVal);
        }
        // Return based on title
        return "\n" + title + "\n\tAuthor: " + author + "\n\tStatus: "
                + status + "\n\tRating (1-5): " + rating + "\n";
    }

    /*
     * Convert book to a string organized by author first. Returns a string 
     * from the given book object
     */
    private String bookToStringByAuthor(Book b) {
        // Declare book descriptor variables
        String title = b.getTitle();
        String author = b.getAuthor();
        String status;
        String rating;
        // Set variables depending on status
        if (readBooks.isBookRead(b)) {
            status = "Read";
        } else {
            status = "Unread";
        }
        int ratingVal = ratings.getRating(b);
        if (ratingVal == 0) {
            rating = "Unrated";
        } else {
            rating = Integer.toString(ratingVal);
        }
        // Return based on author
        return "\n" + author + "\n\tTitle: " + title + "\n\tStatus: "
                + status + "\n\tRating (1-5): " + rating + "\n";
    }

    /*
     * Take an ArrayList of books and return a string where each book is stringified 
     * title first
     */
    private String getBookListStringByTitle(ArrayList<Book> books) {
        String result = "";
        for (Book b : books) {
            result += bookToStringByTitle(b);
        }
        return result;
    }


    /*
     * Take an ArrayList of books and return a string where each book is stringified 
     * author first
     */
    private String getBookListStringByAuthor(ArrayList<Book> books) {
        String result = "";
        for (Book b : books) {
            result += bookToStringByAuthor(b);
        }
        return result;
    }

}
