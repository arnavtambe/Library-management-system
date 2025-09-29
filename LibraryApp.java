package main;

import entity.Book;
import entity.EBook;
import entity.PrintedBook;
import exception.BookNotFoundException;
import service.LibraryService;
import utility.OverdueChecker;
import java.util.*;

public class LibraryApp {
    // Static variables - pure program mein share honge
    private static LibraryService libraryService;
    private static Scanner scanner;
    private static Thread overdueThread;
    
    // Colors for console (optional - for better UI)
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String CYAN = "\u001B[36m";
    public static final String BOLD = "\u001B[1m";
    
    // Main method - program start yahan se hoga
    public static void main(String[] args) {
        // Initialize components
        initializeApplication();
        
        try {
            // Display welcome message
            displayWelcomeMessage();
            
            // Main application loop
            runApplication();
            
        } catch (Exception e) {
            System.out.println(RED + "❌ Unexpected error: " + e.getMessage() + RESET);
            e.printStackTrace();
        } finally {
            // Cleanup resources
            cleanup();
        }
    }
    
    // ==================== INITIALIZATION METHODS ====================
    
    private static void initializeApplication() {
        System.out.println(CYAN + "🚀 Initializing Library Management System..." + RESET);
        
        try {
            // Service initialize karo
            libraryService = new LibraryService();
            
            // Scanner for user input
            scanner = new Scanner(System.in);
            
            // Background threads start karo
            startBackgroundThreads();
            
            System.out.println(GREEN + "✅ Application initialized successfully!" + RESET);
            
        } catch (Exception e) {
            System.out.println(RED + "❌ Failed to initialize application: " + e.getMessage() + RESET);
            System.exit(1);
        }
    }
    
    private static void startBackgroundThreads() {
        try {
            // Overdue checker thread start karo
            OverdueChecker overdueChecker = new OverdueChecker(libraryService);
            overdueThread = new Thread(overdueChecker);
            overdueThread.setDaemon(true); // Daemon thread - main program end hone par automatically end
            overdueThread.start();
            
            System.out.println(GREEN + "✅ Background threads started!" + RESET);
            
        } catch (Exception e) {
            System.out.println(YELLOW + "⚠️ Background threads not started: " + e.getMessage() + RESET);
        }
    }
    
    // ==================== MAIN APPLICATION LOOP ====================
    
    private static void runApplication() {
        boolean running = true;
        
        while (running) {
            try {
                // Main menu display karo
                displayMainMenu();
                
                // User input lelo
                int choice = getIntInput("\n" + CYAN + "Enter your choice (1-10): " + RESET);
                
                // Choice process karo
                running = processUserChoice(choice);
                
            } catch (InputMismatchException e) {
                System.out.println(RED + "❌ Invalid input! Please enter a number." + RESET);
                scanner.nextLine(); // Clear invalid input
            } catch (Exception e) {
                System.out.println(RED + "❌ Error: " + e.getMessage() + RESET);
            }
            
            // Continue karne ke liye wait karo
            if (running) {
                pressEnterToContinue();
            }
        }
    }
    
    // ==================== MENU DISPLAY METHODS ====================
    
 // Simple box design without Unicode
    private static void displayWelcomeMessage() {
        System.out.println(YELLOW + 
            "===============================================================\n" +
            "|                 LIBRARY MANAGEMENT SYSTEM                   |\n" +
            "|                                                             |\n" +
            "|          Manage Books, Issue/Return, Track Availability     |\n" +
            "|                                                             |\n" +
            "===============================================================" + RESET);
    }

    private static void displayMainMenu() {
        System.out.println(YELLOW + 
            "=============================================================\n" +
            "|                         MAIN MENU                         |\n" +
            "|-----------------------------------------------------------|\n" +
            "|  1.   Add New Book                                        |\n" +
            "|  2.   View All Books                                      |\n" +
            "|  3.   Search Books                                        |\n" +
            "|  4.   Issue Book                                          |\n" +
            "|  5.   Return Book                                         |\n" +
            "|  6.   View Available Books                                |\n" +
            "|  7.   View Statistics                                     |\n" +
            "|  8.   Search by Author                                    |\n" +
            "|  9.   System Tools                                        |\n" +
            "| 10.   Exit                                                |\n" +
            "=============================================================" + RESET);
    }
    
    private static void displaySystemToolsMenu() {
        System.out.println(YELLOW + "\n╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║" + BOLD + "                       SYSTEM TOOLS                        " + RESET + YELLOW + "   ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.println("║  1.   View System Status                                     ║");
        System.out.println("║  2.   Clear Screen                                           ║");
        System.out.println("║  3.   View Issued Books                                      ║");
        System.out.println("║  4.   Remove Book                                            ║");
        System.out.println("║  5.   Back to Main Menu                                      ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝" + RESET);
    }
    
    // ==================== CHOICE PROCESSING METHODS ====================
    
    private static boolean processUserChoice(int choice) {
        switch (choice) {
            case 1:
                addNewBook();
                break;
            case 2:
                viewAllBooks();
                break;
            case 3:
                searchBooks();
                break;
            case 4:
                issueBook();
                break;
            case 5:
                returnBook();
                break;
            case 6:
                viewAvailableBooks();
                break;
            case 7:
                viewStatistics();
                break;
            case 8:
                searchBooksByAuthor();
                break;
            case 9:
                systemTools();
                break;
            case 10:
                return exitApplication();
            default:
                System.out.println(RED + "❌ Invalid choice! Please select 1-10." + RESET);
        }
        return true; // Continue running
    }
    
    // ==================== FEATURE METHODS ====================
    
    // 1. Add New Book
    private static void addNewBook() {
        System.out.println(GREEN + "\n📖 === ADD NEW BOOK ===" + RESET);
        
        try {
            // Book type select karo
            System.out.println("\nSelect Book Type:");
            System.out.println("1. Regular Book");
            System.out.println("2. E-Book");
            System.out.println("3. Printed Book");
            
            int bookType = getIntInput("Enter book type (1-3): ");
            
            if (bookType < 1 || bookType > 3) {
                System.out.println(RED + "❌ Invalid book type!" + RESET);
                return;
            }
            
            // Common details input karo
            System.out.println("\nEnter Book Details:");
            String title = getStringInput("Title: ");
            String author = getStringInput("Author: ");
            String isbn = getStringInput("ISBN: ");
            
            Book newBook;
            
            switch (bookType) {
                case 1: // Regular Book
                    int year = getIntInput("Publication Year: ");
                    newBook = new Book(title, author, isbn, year);
                    break;
                    
                case 2: // E-Book
                    double fileSize = getDoubleInput("File Size (MB): ");
                    String format = getStringInput("Format (PDF/EPUB/etc): ");
                    newBook = new EBook(title, author, isbn, fileSize, format);
                    break;
                    
                case 3: // Printed Book
                    int pages = getIntInput("Number of Pages: ");
                    String condition = getStringInput("Condition (New/Good/Fair): ");
                    newBook = new PrintedBook(title, author, isbn, pages, condition);
                    break;
                    
                default:
                    throw new IllegalArgumentException("Invalid book type");
            }
            
            // Book add karo
            libraryService.addBook(newBook);
            
        } catch (Exception e) {
            System.out.println(RED + "❌ Error adding book: " + e.getMessage() + RESET);
        }
    }
    
    // 2. View All Books
    private static void viewAllBooks() {
        System.out.println(CYAN + "\n📚 === ALL BOOKS IN CATALOG ===" + RESET);
        libraryService.viewAllBooks();
    }
    
    // 3. Search Books
    private static void searchBooks() {
        System.out.println(BLUE + "\n🔍 === SEARCH BOOKS ===" + RESET);
        
        String searchTerm = getStringInput("Enter book title to search: ");
        
        if (searchTerm.trim().isEmpty()) {
            System.out.println(RED + "❌ Please enter a search term!" + RESET);
            return;
        }
        
        List<Book> results = libraryService.searchBooks(searchTerm);
        
        if (results.isEmpty()) {
            System.out.println(YELLOW + "📭 No books found matching '" + searchTerm + "'" + RESET);
        } else {
            System.out.println(GREEN + "✅ Found " + results.size() + " book(s):" + RESET);
            for (int i = 0; i < results.size(); i++) {
                System.out.println("\n" + (i + 1) + ".");
                results.get(i).display();
            }
        }
    }
    
    // 4. Issue Book
    private static void issueBook() {
        System.out.println(GREEN + "\n📥 === ISSUE BOOK ===" + RESET);
        
        try {
            String isbn = getStringInput("Enter ISBN of book to issue: ");
            
            // Pehle book details dikhao
            Book book = libraryService.getBookByIsbn(isbn);
            System.out.println("\nBook Details:");
            book.display();
            
            // Confirmation lelo
            String confirm = getStringInput("\nIssue this book? (yes/no): ");
            if (confirm.equalsIgnoreCase("yes")) {
                libraryService.issueBook(isbn);
            } else {
                System.out.println(YELLOW + "Issue cancelled." + RESET);
            }
            
        } catch (BookNotFoundException e) {
            System.out.println(RED + "❌ " + e.getMessage() + RESET);
            System.out.println(YELLOW + "💡 Tip: Use 'View All Books' to see available ISBNs" + RESET);
        } catch (Exception e) {
            System.out.println(RED + "❌ Error issuing book: " + e.getMessage() + RESET);
        }
    }
    
    // 5. Return Book
    private static void returnBook() {
        System.out.println(GREEN + "\n📤 === RETURN BOOK ===" + RESET);
        
        try {
            String isbn = getStringInput("Enter ISBN of book to return: ");
            libraryService.returnBook(isbn);
            
        } catch (BookNotFoundException e) {
            System.out.println(RED + "❌ " + e.getMessage() + RESET);
        } catch (Exception e) {
            System.out.println(RED + "❌ Error returning book: " + e.getMessage() + RESET);
        }
    }
    
    // 6. View Available Books
    private static void viewAvailableBooks() {
        System.out.println(CYAN + "\n✅ === AVAILABLE BOOKS ===" + RESET);
        
        List<Book> availableBooks = libraryService.getAvailableBooks();
        
        if (availableBooks.isEmpty()) {
            System.out.println(YELLOW + "📭 No books available at the moment." + RESET);
        } else {
            System.out.println(GREEN + "📚 " + availableBooks.size() + " books available:" + RESET);
            for (int i = 0; i < availableBooks.size(); i++) {
                System.out.println("\n" + (i + 1) + ".");
                availableBooks.get(i).display();
            }
        }
    }
    
    // 7. View Statistics
    private static void viewStatistics() {
        System.out.println(BLUE + "\n📊 === LIBRARY STATISTICS ===" + RESET);
        libraryService.displayStatistics();
    }
    
    // 8. Search by Author
    private static void searchBooksByAuthor() {
        System.out.println(BLUE + "\n👤 === SEARCH BY AUTHOR ===" + RESET);
        
        String author = getStringInput("Enter author name to search: ");
        
        if (author.trim().isEmpty()) {
            System.out.println(RED + "❌ Please enter an author name!" + RESET);
            return;
        }
        
        List<Book> results = libraryService.searchBooksByAuthor(author);
        
        if (results.isEmpty()) {
            System.out.println(YELLOW + "📭 No books found by author '" + author + "'" + RESET);
        } else {
            System.out.println(GREEN + "✅ Found " + results.size() + " book(s):" + RESET);
            for (int i = 0; i < results.size(); i++) {
                System.out.println("\n" + (i + 1) + ".");
                results.get(i).display();
            }
        }
    }
    
    // 9. System Tools
    private static void systemTools() {
        boolean inToolsMenu = true;
        
        while (inToolsMenu) {
            displaySystemToolsMenu();
            int choice = getIntInput("Enter your choice (1-5): ");
            
            switch (choice) {
                case 1:
                    viewSystemStatus();
                    break;
                case 2:
                    clearScreen();
                    break;
                case 3:
                    viewIssuedBooks();
                    break;
                case 4:
                    removeBook();
                    break;
                case 5:
                    inToolsMenu = false;
                    break;
                default:
                    System.out.println(RED + "❌ Invalid choice!" + RESET);
            }
            
            if (inToolsMenu) {
                pressEnterToContinue();
            }
        }
    }
    
    // ==================== SYSTEM TOOLS METHODS ====================
    
    private static void viewSystemStatus() {
        System.out.println(YELLOW + "\n🔧 === SYSTEM STATUS ===" + RESET);
        System.out.println("Background Tasks: " + libraryService.getBackgroundTaskStatus());
        System.out.println("Total Books: " + libraryService.getTotalBookCount());
        System.out.println("Available Books: " + libraryService.getAvailableBookCount());
        System.out.println("Issued Books: " + libraryService.getIssuedBookCount());
        System.out.println("Java Version: " + System.getProperty("java.version"));
    }
    
    private static void clearScreen() {
        try {
            // Clear screen command
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } catch (Exception e) {
            // Alternative: Print empty lines
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
        displayWelcomeMessage();
    }
    
    private static void viewIssuedBooks() {
        System.out.println(CYAN + "\n📖 === ISSUED BOOKS ===" + RESET);
        
        List<Book> issuedBooks = libraryService.getIssuedBooks();
        
        if (issuedBooks.isEmpty()) {
            System.out.println(YELLOW + "✅ No books currently issued." + RESET);
        } else {
            System.out.println(RED + "📚 " + issuedBooks.size() + " books currently issued:" + RESET);
            for (int i = 0; i < issuedBooks.size(); i++) {
                System.out.println("\n" + (i + 1) + ".");
                issuedBooks.get(i).display();
            }
        }
    }
    
    private static void removeBook() {
        System.out.println(RED + "\n🗑️ === REMOVE BOOK ===" + RESET);
        
        try {
            String isbn = getStringInput("Enter ISBN of book to remove: ");
            
            // Pehle confirmation lelo
            Book book = libraryService.getBookByIsbn(isbn);
            System.out.println("\nBook to remove:");
            book.display();
            
            String confirm = getStringInput("\nAre you sure you want to remove this book? (yes/no): ");
            if (confirm.equalsIgnoreCase("yes")) {
                libraryService.removeBook(isbn);
            } else {
                System.out.println(YELLOW + "Removal cancelled." + RESET);
            }
            
        } catch (BookNotFoundException e) {
            System.out.println(RED + "❌ " + e.getMessage() + RESET);
        } catch (Exception e) {
            System.out.println(RED + "❌ Error removing book: " + e.getMessage() + RESET);
        }
    }
    
    // ==================== UTILITY METHODS ====================
    
    private static boolean exitApplication() {
        System.out.println(YELLOW + "\n⚠️  Are you sure you want to exit? (yes/no): " + RESET);
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("yes")) {
            System.out.println(GREEN + "\n✅ Thank you for using Library Management System!" + RESET);
            System.out.println(CYAN + "👋 Goodbye!" + RESET);
            return false; // Stop application
        }
        return true; // Continue application
    }
    
    private static void cleanup() {
        System.out.println(YELLOW + "\n🧹 Cleaning up resources..." + RESET);
        
        try {
            if (libraryService != null) {
                libraryService.cleanup();
            }
            if (scanner != null) {
                scanner.close();
            }
            System.out.println(GREEN + "✅ Cleanup completed successfully!" + RESET);
            
        } catch (Exception e) {
            System.out.println(RED + "❌ Error during cleanup: " + e.getMessage() + RESET);
        }
    }
    
    private static void pressEnterToContinue() {
        System.out.println(YELLOW + "\n⏎ Press Enter to continue..." + RESET);
        scanner.nextLine();
    }
    
    // ==================== INPUT VALIDATION METHODS ====================
    
    private static String getStringInput(String prompt) {
        System.out.print(CYAN + prompt + RESET);
        return scanner.nextLine().trim();
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(CYAN + prompt + RESET);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println(RED + "❌ Invalid input! Please enter a valid number." + RESET);
            }
        }
    }
    
    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(CYAN + prompt + RESET);
                double value = Double.parseDouble(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println(RED + "❌ Invalid input! Please enter a valid decimal number." + RESET);
            }
        }
    }
}