
/**
 * GUIView.java
 * Supports the GUI for LA4 in CSC 335
 * Authors: Steven George and Kory Smith
 * Uses swing
 */

 import java.awt.BorderLayout;
 import java.awt.FlowLayout;
 import java.awt.CardLayout;
 import java.awt.event.*;
 import java.io.File;
 
 import javax.swing.*;
 import java.awt.Component;
 import java.awt.Dimension;
 
 public class GUIView extends JFrame {
 
     // Set up important instance variables
     private LibraryController libraryController;
     private JPanel panel;
     private CardLayout cardLayout;
 
     // Constructor establishes controller and layout
     public GUIView() {
 
         libraryController = new LibraryController();
         cardLayout = new CardLayout();
         setUp();
     }
 
     /**
      * setUp the gui. Set its size, add menu items for each option of the program.
      * Then add actionListener 's for every menu item. In each action listener call
      * the function to create the required panel, deleting the previous version to
      * avoid
      * fields containing old values.
      */
     private void setUp() {
 
         this.setSize(1000, 600);
         panel = new JPanel();
         cardLayout = new CardLayout(); // Initialize the CardLayout
         panel.setLayout(cardLayout); // Set the CardLayout for this panel
         this.add(panel, BorderLayout.CENTER);
 
         // Panels that only need to be created once.
         createWelcomePanel();
         createAddBooksByFilePanel();
 
         // Show the welcome panel
         cardLayout.show(panel, "welcomePanel");
 
         // Add a window listener for closing the app
         this.addWindowListener(new WindowAdapter() {
             public void windowClosing(WindowEvent windowEvent) {
                 System.exit(0);
             }
         });
 
         // Create the menu bar
         JMenuBar menuBar = new JMenuBar();
 
         // Add search option in menu bar with different options
         JMenu searchMenu = new JMenu("Search by...");
         JMenuItem searchTitle = new JMenuItem("Title");
         JMenuItem searchAuthor = new JMenuItem("Author");
         JMenuItem searchRating = new JMenuItem("Rating");
         searchMenu.add(searchTitle);
         searchMenu.add(searchAuthor);
         searchMenu.add(searchRating);
         menuBar.add(searchMenu);
 
         // Add event listeners for searchMenu
         searchTitle.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent event) {
                 removePanelByName("searchByTitlePanel");
                 createSearchByTitlePanel("Title");
                 cardLayout.show(panel, "searchByTitlePanel");
             }
         });
 
         searchAuthor.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent event) {
                 removePanelByName("searchByAuthorPanel");
                 createSearchByAuthorPanel("Author");
                 cardLayout.show(panel, "searchByAuthorPanel");
             }
         });
 
         searchRating.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent event) {
                 removePanelByName("searchByRatingPanel");
                 createSearchByRatingPanel("Rating");
                 cardLayout.show(panel, "searchByRatingPanel");
             }
         });
 
         // Add get all books option in the menu bar
         JMenu getBooksMenu = new JMenu("Get All Books By...");
         JMenuItem getBooksByTitle = new JMenuItem("Title");
         JMenuItem getBooksByAuthor = new JMenuItem("Author");
         JMenuItem getAllReadBooks = new JMenuItem("Status: read");
         JMenuItem getAllUnreadBooks = new JMenuItem("Status: unread");
         getBooksMenu.add(getBooksByTitle);
         getBooksMenu.add(getBooksByAuthor);
         getBooksMenu.add(getAllReadBooks);
         getBooksMenu.add(getAllUnreadBooks);
         menuBar.add(getBooksMenu);
 
         // Add the event listeners for the get all books options
         getBooksByTitle.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent event) {
                 getAllBooksByTitle();
             }
         });
 
         getBooksByAuthor.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent event) {
                 getAllBooksByAuthor();
             }
         });
 
         getAllReadBooks.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent event) {
                 getAllReadBooks();
             }
         });
 
         getAllUnreadBooks.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent event) {
                 getAllUnreadBooks();
             }
         });
 
         // Add the add book option in the menu bar
         JButton addBookButton = new JButton("Add Book");
         menuBar.add(addBookButton);
 
         // Add the event listener for the add book option
         addBookButton.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent event) {
                 removePanelByName("addBookPanel");
                 createAddBookPanel();
                 cardLayout.show(panel, "addBookPanel");
             }
         });
 
         // Add the set to read option in the menu bar
         JButton setToReadButton = new JButton("Set Book to Read");
         menuBar.add(setToReadButton);
 
         // Add action listener for set to read
         setToReadButton.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent event) {
                 removePanelByName("setToReadPanel");
                 createSetToReadPanel();
                 cardLayout.show(panel, "setToReadPanel");
             }
         });
 
         // Add the rate book option in the menu bar
         JButton rateBookButton = new JButton("Rate Book");
         menuBar.add(rateBookButton);
 
         // Add rate book action listener
         rateBookButton.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent event) {
                 removePanelByName("rateBookPanel");
                 createRateBookPanel();
                 cardLayout.show(panel, "rateBookPanel");
             }
         });
 
         // Add the suggest book option in the menu bar
         JButton suggestBookButton = new JButton("Suggest Book");
         menuBar.add(suggestBookButton);
 
         // Add the event listener for the suggestBook button
         suggestBookButton.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent event) {
                 suggestBook();
             }
         });
 
         // Add the add books by file option in the menu bar
         JButton addBookByFileButton = new JButton("Add Book(s) By File");
         // menuBar.add(addBookMenu);
         menuBar.add(addBookByFileButton);
 
         // Add the event listener for the addBookByFile button
         addBookByFileButton.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent event) {
                 cardLayout.show(panel, "addBooksByFilePanel");
             }
         });
 
         // Add the menu bar to the GUI
         this.setJMenuBar(menuBar);
 
     }
 
         /**
      * remove a panel by its name. This is useful when recreating panels and we don't 
      * want issues getting panels from the boxlayout
      * @param name
      */
     private void removePanelByName(String name) {
         // For each compnent
         for (int i = 0; i < panel.getComponentCount(); i++) {
             Component c = panel.getComponent(i);
             // If component is a panel
             if (c instanceof JPanel) {
                 // Remove the panel and end loop since only one should exist
                 if (c.getName() != null && (name.compareTo(c.getName()) == 0)) {
                     panel.remove(i);
                     return;
                 }
             }
         }
 
     }
 
     // Creates the welcome panel and adds to panel since first thing seen when
     private void createWelcomePanel() {
         JPanel welcomePanel = new JPanel();
         welcomePanel.add(new JLabel("Welcome to the Library\nPlease select an option from the menu bar."));
         welcomePanel.add(new JLabel("Authors: Steven George and Kory Smith"));
         panel.add(welcomePanel, "welcomePanel");
 
     }
 
     /**
      * Create the add book panel by using the box layout to stack labels and fields
      * for each part of adding a book. Then add the event listener for the
      * submission
      */
     private void createAddBookPanel() {
         JPanel addBookPanel = new JPanel();
         // So items will be stacked
         addBookPanel.setLayout(new BoxLayout(addBookPanel, BoxLayout.Y_AXIS));
 
         // Set up the title field and label
         JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
         JTextField bookTitleField = new JTextField(10);
         titlePanel.add(new JLabel("Book Title"));
         titlePanel.add(bookTitleField);
         addBookPanel.add(titlePanel);
 
         // Set up author label and field to be horizontal
         JPanel authorPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
         JTextField bookAuthorField = new JTextField(10);
         authorPanel.add(new JLabel("Author"));
         authorPanel.add(bookAuthorField);
         addBookPanel.add(authorPanel);
 
         // Set up the is read question to be horizontal
         JPanel isReadPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
         JRadioButton yesButton = new JRadioButton("Yes");
         JRadioButton noButton = new JRadioButton("No");
         // buttonGroup ensures only one can be selected
         ButtonGroup radioButtons = new ButtonGroup();
         radioButtons.add(yesButton);
         radioButtons.add(noButton);
         isReadPanel.add(new JLabel("Have you read this book?"));
         isReadPanel.add(yesButton);
         isReadPanel.add(noButton);
         addBookPanel.add(isReadPanel);
 
         // Create the ratings selection
         // https://docs.oracle.com/javase/tutorial/uiswing/components/combobox.html
         JPanel ratingPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
         String[] ratings = { "Unrated", "1", "2", "3", "4", "5" };
         JComboBox<String> ratingsBox = new JComboBox<String>(ratings);
         ratingsBox.setSelectedIndex(0);
         ratingPanel.add(new JLabel("Rating 1-5 (Optional)"));
         ratingPanel.add(ratingsBox);
         addBookPanel.add(ratingPanel);
 
         // Create the submit button
         JButton enter = new JButton("Add New Book");
         addBookPanel.add(enter);
 
         JPanel aCenteredPanel = new JPanel();
         aCenteredPanel.add(addBookPanel, BorderLayout.CENTER);
 
         panel.add(aCenteredPanel, "addBookPanel");
 
         enter.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent event) {
                 String title = bookTitleField.getText();
                 String author = bookAuthorField.getText();
                 boolean hasRead = yesButton.isSelected();
                 int rating = ratingsBox.getSelectedIndex();
                 addNewBook(title, author, hasRead, rating);
 
             }
         });
 
     }
     
 
     /**
      * Add a new book using the library controller and by presenting the response on
      * the
      * gui
      * 
      * @param title   String title
      * @param author  String author
      * @param hasRead boolean if been read
      * @param rating  int rating 1-5
      */
     private void addNewBook(String title, String author, boolean hasRead, int rating) {
         boolean wasAdded = libraryController.addBook(title, author, hasRead, rating);
         removePanelByName("addBookResultPanel");
         JPanel resultPanel = new JPanel();
         JLabel resultLabel;
         System.out.println("result wasAdded is " + wasAdded);
         if (wasAdded) {
             resultLabel = new JLabel("Book successfully added");
         } else {
             resultLabel = new JLabel(
                     "Book not added. Please try again. No repeat titles allowed. No blank text fields allowed");
         }
         resultPanel.add(resultLabel);
         panel.add(resultPanel, "addBookResultPanel");
         cardLayout.show(panel, "addBookResultPanel");
 
     }
 
 
     /**
      * Create search by title panel which has only a row with a title field and submit 
      * button
      * @param searchTerm String name of panel to create 
      */
     private void createSearchByTitlePanel(String searchTerm) {
 
         String labelName = "Search by " + searchTerm;
         String panelName = "searchBy" + searchTerm + "Panel";
 
         JPanel searchPanel = new JPanel();
         JLabel searchLabel = new JLabel(labelName);
         JTextField searchTextField = new JTextField(10);
         JButton searchButton = new JButton("Search");
 
         searchPanel.add(searchLabel);
         searchPanel.add(searchTextField);
         searchPanel.add(searchButton);
 
         panel.add(searchPanel, panelName);
 
         searchButton.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent event) {
                 String str = searchTextField.getText();
                 searchByTitle(str);
 
             }
         });
 
     }
 
     /**
      * Create search by author panel which has only a row with a title field and submit 
      * button
      * @param searchTerm String name of panel to create 
      */
     private void createSearchByAuthorPanel(String searchTerm) {
 
         String labelName = "Search by " + searchTerm;
         String panelName = "searchBy" + searchTerm + "Panel";
 
         JPanel searchPanel = new JPanel();
         JLabel searchLabel = new JLabel(labelName);
         JTextField searchTextField = new JTextField(10);
         JButton searchButton = new JButton("Search");
 
         searchPanel.add(searchLabel);
         searchPanel.add(searchTextField);
         searchPanel.add(searchButton);
 
         panel.add(searchPanel, panelName);
 
         searchButton.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent event) {
                 String str = searchTextField.getText();
                 searchByAuthor(str);
 
             }
         });
 
     }
 
     /**
      * Create search by rating panel which uses a ratingsBox to get rating
      * @param searchTerm String name of panel to create 
      */
     private void createSearchByRatingPanel(String searchTerm) {
 
         String labelName = "Search by " + searchTerm;
         String panelName = "searchBy" + searchTerm + "Panel";
 
         JPanel searchPanel = new JPanel();
         JLabel searchLabel = new JLabel(labelName);
         JButton searchButton = new JButton("Search");
 
         String[] ratings = { "1", "2", "3", "4", "5" };
         JComboBox<String> ratingsBox = new JComboBox<String>(ratings);
         ratingsBox.setSelectedIndex(0);
 
         searchPanel.add(searchLabel);
         searchPanel.add(ratingsBox);
         searchPanel.add(searchButton);
 
         panel.add(searchPanel, panelName);
 
         searchButton.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent event) {
                 String str = ratingsBox.getItemAt(ratingsBox.getSelectedIndex());
                 searchByRating(str);
 
             }
         });
 
     }
 
     /**
      * Create the rate book panel which rates by title. Adds event listener which makes 
      * call to function using library controller
      */
     private void createRateBookPanel() {
         String panelName = "rateBookPanel";
         String labelName = "Rate book by title:";
         JPanel searchPanel = new JPanel();
         JLabel searchLabel = new JLabel(labelName);
         JTextField searchTextField = new JTextField(10);
         JButton searchButton = new JButton("Rate");
 
         String[] ratings = { "1", "2", "3", "4", "5" };
         JComboBox<String> ratingsBox = new JComboBox<String>(ratings);
         ratingsBox.setSelectedIndex(0);
 
         searchPanel.add(searchLabel);
         searchPanel.add(searchTextField);
         searchPanel.add(ratingsBox);
         searchPanel.add(searchButton);
 
         panel.add(searchPanel, panelName);
 
         searchButton.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent event) {
                 rateBook(searchTextField.getText(), ratingsBox.getItemAt(ratingsBox.getSelectedIndex()));
             }
         });
 
     }
 
     /**
      * Create add books by file panel. Opens up file directory on local machine. 
      * Adds events listener which calls to function that handles library controller.
      */
     private void createAddBooksByFilePanel() {
         String panelName = "addBooksByFilePanel";
         String labelName = "Enter file name";
         JPanel searchPanel = new JPanel();
         JLabel searchLabel = new JLabel(labelName);
         JFileChooser fileChooser = new JFileChooser();
         fileChooser.setCurrentDirectory(new File(System.getProperty("user.dir")));
 
         searchPanel.add(searchLabel);
         searchPanel.add(fileChooser);
 
         panel.add(searchPanel, panelName);
 
         fileChooser.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent event) {
                 addBooksByFile(fileChooser.getSelectedFile().getAbsolutePath());
 
             }
         });
     }
 
 
     /**
      *  Create the set to read panel which searches a book by title and has an event listener
      * to call the library controller.
      */
     private void createSetToReadPanel() {
 
         String labelName = "Set to read by title:";
         String panelName = "setToReadPanel";
 
         JPanel searchPanel = new JPanel();
         JLabel searchLabel = new JLabel(labelName);
         JTextField searchTextField = new JTextField(10);
         JButton searchButton = new JButton("Enter");
 
         searchPanel.add(searchLabel);
         searchPanel.add(searchTextField);
         searchPanel.add(searchButton);
 
         panel.add(searchPanel, panelName);
 
         searchButton.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent event) {
                 String str = searchTextField.getText();
                 setToRead(str);
 
             }
         });
 
     }
 
     /**
      * Set a book to read by title and return the result in a new panel. 
      * @param title String title of book
      */
     private void setToRead(String title) {
         boolean result = libraryController.setToRead(title);
         removePanelByName("setToReadResultPanel");
         String resultString;
         if (result) {
             resultString = title + " set to read";
         } else {
             resultString = title + " not set to read. Please ensure the book exists in the library.";
         }
         JPanel resultPanel = new JPanel();
         JLabel resultLabel = new JLabel(resultString);
         resultPanel.add(resultLabel);
         panel.add(resultPanel, "setToReadResultPanel");
         cardLayout.show(panel, "setToReadResultPanel");
 
     }
 
 
     /**
      * Search for book by title using the library controller and display panel with result
      * @param title String title of book
      */
     private void searchByTitle(String title) {
         String result = libraryController.searchByTitle(title);
         removePanelByName("searchByTitleResultPanel");
         JPanel resultPanel = new JPanel();
         JLabel resultLabel = new JLabel(result);
         resultPanel.add(resultLabel);
         panel.add(resultPanel, "searchByTitleResultPanel");
         cardLayout.show(panel, "searchByTitleResultPanel");
 
     }
 
     // USE JTextArea to show text and display new lines to handle library controller 
     // formatting and to allow scrolling by adding columns and placing the result area
     // in a JScrollPane
 
     /**
      * Search for book by author using the library controller and display panel with result
      * @param author String title of book
      */
     private void searchByAuthor(String author) {
         String result = libraryController.searchByAuthor(author);
         removePanelByName("searchByAuthorResultPanel");
 
         JTextArea resultArea = new JTextArea();
         resultArea.setText(result);
         resultArea.setEditable(false);
         resultArea.setLineWrap(true);
         resultArea.setRows(1);
         resultArea.setColumns(1);
         resultArea.setCaretPosition(0);
 
         JScrollPane scrollPane = new JScrollPane(resultArea);
         scrollPane.setPreferredSize(new Dimension(700, 400));
 
         JPanel resultPanel = new JPanel();
 
         resultPanel.add(scrollPane);
 
         panel.add(resultPanel, "searchByAuthorResultPanel");
         cardLayout.show(panel, "searchByAuthorResultPanel");
 
     }
 
     /**
      * Search for books by rating using the library controller and display panel with result
      * @param author String rating. Should be int 1-5
      */
     private void searchByRating(String str) {
         int rating = 0;
         try {
             rating = Integer.parseInt(str);
         } catch (NumberFormatException e) {
             System.out.println("Error parsing int");
 
         }
         String result = libraryController.searchByRating(rating);
         removePanelByName("searchByRatingResultPanel");
 
         JTextArea resultArea = new JTextArea();
         resultArea.setText(result);
         resultArea.setEditable(false);
         resultArea.setLineWrap(true);
         JPanel resultPanel = new JPanel();
         resultArea.setRows(1);
         resultArea.setColumns(1);
         resultArea.setCaretPosition(0);
         JScrollPane scrollPane = new JScrollPane(resultArea);
         scrollPane.setPreferredSize(new Dimension(700, 400));
         resultPanel.add(scrollPane);
         panel.add(resultPanel, "searchByRatingResultPanel");
         cardLayout.show(panel, "searchByRatingResultPanel");
 
     }
 
     /**
      * Rate a book using a given title and rating string that is sent to library 
      * controller. Displays the result in a new panel
      * @param title String title. 
      * @param rating String rating 1-5. Will be parsed
      */
     private void rateBook(String title, String rating) {
         int rate = Integer.parseInt(rating);
         boolean result = libraryController.rateBook(title, rate);
         String resultString;
         if (result) {
             resultString = "Book successfully rated";
         } else {
             resultString = "Book not rated. Please Ensure the book exists in the library";
         }
         removePanelByName("rateBookResultPanel");
         JPanel resultPanel = new JPanel();
         JLabel resultLabel = new JLabel(resultString);
         resultPanel.add(resultLabel);
         panel.add(resultPanel, "rateBookResultPanel");
         cardLayout.show(panel, "rateBookResultPanel");
 
     }
 
     /**
      * Call libraryController to get all books by title and places the results in a 
      * new panel that can scroll.
      */
     private void getAllBooksByTitle() {
         String result = libraryController.getAllBooksByTitle();
         removePanelByName("getAllBooksByTitleResultPanel");
         JTextArea resultArea = new JTextArea();
         resultArea.setText(result);
         resultArea.setEditable(false);
         resultArea.setLineWrap(true);
         JPanel resultPanel = new JPanel();
         resultArea.setRows(1);
         resultArea.setColumns(1);
         resultArea.setCaretPosition(0);
         JScrollPane scrollPane = new JScrollPane(resultArea);
         scrollPane.setPreferredSize(new Dimension(700, 400));
         resultPanel.add(scrollPane);
         panel.add(resultPanel, "getAllBooksByTitleResultPanel");
         cardLayout.show(panel, "getAllBooksByTitleResultPanel");
     };
 
     /**
      * Call libraryController to get all books by author and places the results in a 
      * new panel that can scroll.
      */
     private void getAllBooksByAuthor() {
         String result = libraryController.getAllBooksByAuthor();
         removePanelByName("getAllBooksByAuthorResultPanel");
         JTextArea resultArea = new JTextArea();
         resultArea.setText(result);
         resultArea.setEditable(false);
         resultArea.setLineWrap(true);
         JPanel resultPanel = new JPanel();
         resultArea.setRows(1);
         resultArea.setColumns(1);
         resultArea.setCaretPosition(0);
         JScrollPane scrollPane = new JScrollPane(resultArea);
         scrollPane.setPreferredSize(new Dimension(700, 400));
         resultPanel.add(scrollPane);
         panel.add(resultPanel, "getAllBooksByAuthorResultPanel");
         cardLayout.show(panel, "getAllBooksByAuthorResultPanel");
     };
 
     /**
      * Call libraryController to get all books by status: read and places the results in a 
      * new panel that can scroll.
      */
     private void getAllReadBooks() {
         String result = libraryController.getAllReadBooks();
         removePanelByName("getAllReadBooksResultPanel");
         JTextArea resultArea = new JTextArea();
         resultArea.setText(result);
         resultArea.setEditable(false);
         resultArea.setLineWrap(true);
         JPanel resultPanel = new JPanel();
         resultArea.setRows(1);
         resultArea.setColumns(1);
         resultArea.setCaretPosition(0);
 
         JScrollPane scrollPane = new JScrollPane(resultArea);
         scrollPane.setPreferredSize(new Dimension(700, 400));
         resultPanel.add(scrollPane);
         panel.add(resultPanel, "getAllReadBooksResultPanel");
         cardLayout.show(panel, "getAllReadBooksResultPanel");
     };
 
     /**
      * Call libraryController to get all books by status: unread and places the results in a 
      * new panel that can scroll.
      */
     private void getAllUnreadBooks() {
         String result = libraryController.getAllUnreadBooks();
         removePanelByName("getAllUnreadBooksResultPanel");
         JTextArea resultArea = new JTextArea();
         resultArea.setText(result);
         resultArea.setEditable(false);
         resultArea.setLineWrap(true);
         JPanel resultPanel = new JPanel();
         resultArea.setRows(1);
         resultArea.setColumns(1);
         resultArea.setCaretPosition(0);
         JScrollPane scrollPane = new JScrollPane(resultArea);
         scrollPane.setPreferredSize(new Dimension(700, 400));
         resultPanel.add(scrollPane);
         panel.add(resultPanel, "getAllUnreadBooksResultPanel");
         cardLayout.show(panel, "getAllUnreadBooksResultPanel");
     };
 
     /**
      * Get a random book from library controller and display in a new result panel
      */
     private void suggestBook() {
         String result = libraryController.getSuggestion();
         removePanelByName("suggestBookResultPanel");
         JTextArea resultArea = new JTextArea();
         resultArea.setText(result);
         resultArea.setEditable(false);
         resultArea.setLineWrap(true);
         JPanel resultPanel = new JPanel();
         resultArea.setRows(1);
         resultArea.setColumns(1);
         resultArea.setCaretPosition(0);
         JScrollPane scrollPane = new JScrollPane(resultArea);
         scrollPane.setPreferredSize(new Dimension(700, 400));
         resultPanel.add(scrollPane);
         panel.add(resultPanel, "suggestBookResultPanel");
         cardLayout.show(panel, "suggestBookResultPanel");
     };
 
     /**
      * Add books by a file name. Gives file path to library controller and displays results
      * @param file absolute file path to file.
      */
     private void addBooksByFile(String file) {
         String result = libraryController.addBookByFile(file);
         removePanelByName("addBooksByFileResultPanel");
         JTextArea resultArea = new JTextArea();
         resultArea.setText(result);
         resultArea.setEditable(false);
         resultArea.setLineWrap(true);
         JPanel resultPanel = new JPanel();
         resultArea.setRows(1);
         resultArea.setColumns(1);
         resultArea.setCaretPosition(0);
         JScrollPane scrollPane = new JScrollPane(resultArea);
         scrollPane.setPreferredSize(new Dimension(700, 400));
         resultPanel.add(scrollPane);
         panel.add(resultPanel, "addBooksByFileResultPanel");
         cardLayout.show(panel, "addBooksByFileResultPanel");
     }
 
     public static void main(String[] args) {
         GUIView view = new GUIView();
         // view.start();
         view.setVisible(true);
 
     }
 
 }