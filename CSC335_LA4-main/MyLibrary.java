/*
 * CSC335 Large Assignment 2
 * 
 * MyLibrary.java
 * Authors: Steven George & Kory Smith
 * Purpose: Main class for the MyLibrary program. Handles user input and
 * interaction with the LibraryController class.
 * 
 * Maintaining encapsulation:
 * - Only calls methods from the LibraryController class
 * - No public methods
 * - Transfer of information is only strings and Boolean. 
 * - MyLibrary stores no data
 */

public class MyLibrary {

    // Create a LibraryController object to handle the library operations
    private static LibraryController libraryController = new LibraryController();

    public static void main(String[] args) {
        // Entry point for the program, runs the main user interface loop
        displayWelcomeMessage();

        boolean running = true;
        while (running) {
            displayMenu();
            String command = getUserInput();
            switch (command.toLowerCase()) {
                case "search":
                    handleSearch(); // Handles searching for a book by title, author, or rating
                    break;
                case "addbook":
                    handleAddBook(); // Handles adding a book to the library
                    break;
                case "settoread":
                    handleSetToRead(); // Handles setting a book to read
                    break;
                case "rate":
                    handleRateBook(); // Handles rating a book by title
                    break;
                case "getbooks":
                    handleGetBooks(); // Handles getting all books in the library by title, author, or read status
                    break;
                case "suggestread":
                    handleSuggestRead(); // Handles suggesting a book to read
                    break;
                case "addbooks":
                    handleAddBooksFromFile(); // Handles adding books from a .txt file to the library (Format:
                                              // Title;Author)
                    break;
                case "exit":
                    running = false;
                    displayGoodbyeMessage(); // Exits the program
                    break;
                default:
                    System.out.println("Invalid command. Please try again.");
            }
        }
    }

    // Display welcome message to the user
    private static void displayWelcomeMessage() {
        System.out.println("\nWelcome to MyLibrary!");
        System.out.println("Use the following commands to edit your library");
        System.out.println("Only one book of the same title may be added");
    }

    // Handles adding books from a file specified by the user
    private static void handleAddBooksFromFile() {
        System.out.println("Please enter the file name (must include type eg: '.txt'):");
        String fileName = System.console().readLine();
        // Call the controller method to add books from the file
       String result = libraryController.addBookByFile(fileName);
        // check if the file was read successfully
        System.out.println(result);

    }

    // Display the main menu to the user
    private static void displayMenu() {
        System.out.println("\n\nPlease enter a command:");
        System.out.println("Search - Search for a book by title, author, or rating");
        System.out.println("AddBook - Add a book to the library");
        System.out.println("SetToRead - Set a book to read");
        System.out.println("Rate - Rate a book");
        System.out.println("GetBooks - Get all books in the library");
        System.out.println("SuggestRead - Suggest a book to read");
        System.out.println("AddBooks - Add books from a file");
        System.out.println("Exit - Exit the program");
    }

    // Display goodbye message to the user
    private static void displayGoodbyeMessage() {
        System.out.println("Goodbye!");
    }

    // Get user input from the console
    private static String getUserInput() {
        System.out.print("Enter command: ");
        return System.console().readLine();
    }

    // Allow the user to choose a method for searching: by title, author, year,
    // genre, or rating (1-5, respectively)
    // returns a book or list of books that match the search term
    private static void handleSearch() {
        System.out.print("Enter search type (title, author or rating): ");
        String searchType = System.console().readLine();
        System.out.print("Enter search term: ");
        String searchTerm = System.console().readLine();
        if ((searchType.toLowerCase()).compareTo("title") == 0) {
            // Search for books by title by passing the search term to the controller
            String result = libraryController.searchByTitle(searchTerm);
            System.out.print(result);
            System.out.print("\nPress enter to continue");
            System.console().readLine();
        } else if ((searchType.toLowerCase()).compareTo("author") == 0) {
            // Search for books by author by passing the search term to the controller
            String result = libraryController.searchByAuthor(searchTerm);
            System.out.print(result);
            System.out.print("\nPress enter to continue");
            System.console().readLine();
        } else {
            try {
                int rating = Integer.parseInt(searchTerm);
                // Search for books by rating by passing the search term to the controller
                String result = libraryController.searchByRating(rating);
                System.out.print(result);
                System.out.print("\nPress enter to continue");
                System.console().readLine();
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please try again");
            }

        }

    }

    /*
     * Handle adding a book. Asks for rating if user has read the book
     */
    private static void handleAddBook() {
        System.out.print("Enter title of book you want to add: ");
        String addTitle = System.console().readLine();
        System.out.print("Enter author of book you want to add: ");
        String addAuthor = System.console().readLine();
        System.out.print("Have you read this book y/n: ");
        String readBook = System.console().readLine();
        if (readBook.toLowerCase().equals("y")) {
            System.out.print("Please rate the book 1 through 5: ");
            int rating = Integer.parseInt(System.console().readLine());
            // Call the controller method to add the book to the library with a rating
            if (rating >= 1 && rating <= 5){
                boolean wasAdded = libraryController.addBook(addTitle, addAuthor, true, rating);
                if (wasAdded){
                    System.out.println("Book successfully added");
                } else{
                    System.out.println("\nBook not added. No repeat titles. Fields cannot be empty");
                }
            } else{
                System.out.println("\nInvalid input. Please match the expected input\n" +
                "Press enter to continue");
        System.console().readLine();
            }
        } else if (readBook.toLowerCase().equals("n")) {
            // Call the controller method to add the book to the library without a rating
            boolean wasAdded = libraryController.addBook(addTitle, addAuthor, false, 0);
            if (wasAdded){
                System.out.println("Book successfully added");
            } else{
                System.out.println("\nBook not added. No repeat titles. Fields cannot be empty");
            }
        } else {
            System.out.println("\nInvalid input. Please match the expected input\n" +
                    "Press enter to continue");
            System.console().readLine();
        }
    }
    // Set a book to read 
    private static void handleSetToRead() {
        // Ask user what book the want to update
        System.out.print("Enter title of book you want to set to read: ");
        String readTitle = System.console().readLine();
        // Call the controller method to set the book to read
        Boolean wasMarkedRead = libraryController.setToRead(readTitle);

        if (wasMarkedRead) {
            System.out.print("Book set to read successfully!. \nPress enter to continue.");
            System.console().readLine();

        } else {
            System.out.print(
                    "\nOperation failed. Please ensure the book exists in the library.\nPress enter to continue.");
            System.console().readLine();
        }

    }

    // Handles rating a book by title passes the title and rating to the controller
    private static void handleRateBook() {
        // Ask the user what book they want to rate
        System.out.print("Enter title of book you want to rate: ");
        String rateTitle = System.console().readLine();
        // Ask the user what rating they want to give the book
        System.out.print("Enter rating (1-5) for the book: ");
        int rating = 0;
        boolean validInput = false;
        while (!validInput) {
            try {
                String input = System.console().readLine();
                rating = Integer.parseInt(input);
                validInput = true; // Exit the loop if parsing is successful
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }

        // Call the controller method to rate the book
        Boolean wasRated = libraryController.rateBook(rateTitle, rating);
        if (wasRated) {
            // Print success message
            System.out.println("Book rated successfully!\n");
        } else {
            System.out.println("\nOperation failed... \n"
                    + "Please Ensure the book exists in the library and the rating is between 1 and 5.\n");

            System.err.println("\nPress enter to continue");
            System.console().readLine();
        }

    }

    // Handles getting all books in the library by title, author, or read status
    // passes the search type to the controller to get the books
    private static void handleGetBooks() {
        System.out.print("Enter get type (title, author or read/unread): ");
        String searchType = System.console().readLine();
        String result;
        if ((searchType.toLowerCase()).compareTo("title") == 0) {
            // call the controller method to get all books by title
            result = libraryController.getAllBooksByTitle();
            System.out.println(result);
            System.out.println("Press enter to continue");
            System.console().readLine();
        } else if ((searchType.toLowerCase()).compareTo("author") == 0) {
            // call the controller method to get all books by author
            result = libraryController.getAllBooksByAuthor();
            System.out.println(result);
            System.out.println("Press enter to continue");
            System.console().readLine();
        } else if ((searchType.toLowerCase()).compareTo("read") == 0) {
            // call the controller method to get all read books
            result = libraryController.getAllReadBooks();
            System.out.println(result);
            System.out.println("Press enter to continue");
            System.console().readLine();
        } else if ((searchType.toLowerCase()).compareTo("unread") == 0) {
            // call the controller method to get all unread books
            result = libraryController.getAllUnreadBooks();
            System.out.println(result);
            System.out.println("Press enter to continue");
            System.console().readLine();
        } else {
            System.out.print(
                    "Operation failed... Please enter a valid search type.\nPress enter to continue.");
            System.console().readLine();
        }

    }

    // Handles suggesting a book to read
    private static void handleSuggestRead() {
        System.out.print("\nSuggested read:\n");
        // Call the controller method to get a suggested book
        String suggested = libraryController.getSuggestion();
        System.out.println(suggested);
        System.out.println("Press enter to continue");
        System.console().readLine();
    }

	public static void setLibraryController(LibraryController libraryController2) {
		// TODO Auto-generated method stub
		
		libraryController = libraryController2;
	}

}
