package service;

import entity.Book;
import entity.EBook;
import entity.PrintedBook;
import exception.BookNotFoundException;
import utility.FileUtility;
import utility.OverdueChecker;
import java.util.*;

public class LibraryService {
    // Collections declare karo
    private ArrayList<Book> catalog;          // All books store karne ke liye
    private Map<String, Book> bookMap;        // Fast search ke liye ISBN se
    
    // Multithreading variables add karo
    private OverdueChecker overdueChecker;
    private Thread overdueThread;
    
    // Constructor
    public LibraryService() {
        // Collections initialize karo
        this.catalog = new ArrayList<>();
        this.bookMap = new HashMap<>();
        
        // Existing data load karo
        loadInitialData();
        
        // Background tasks start karo
        startBackgroundTasks();
        
        System.out.println("🚀 Library Service initialized successfully!");
        System.out.println("📚 Total books in catalog: " + catalog.size());
    }
    
    // Background tasks start karne ka method
    private void startBackgroundTasks() {
        try {
            // Overdue checker start karo
            overdueChecker = new OverdueChecker(this);
            overdueThread = new Thread(overdueChecker);
            overdueThread.setDaemon(true);
            overdueThread.start();
            
            System.out.println("✅ Background tasks started successfully!");
            
        } catch (Exception e) {
            System.out.println("❌ Failed to start background tasks: " + e.getMessage());
        }
    }
    
    // Cleanup method
    public void cleanup() {
        System.out.println("🧹 Performing library service cleanup...");
        
        try {
            // Final save to file
            FileUtility.saveBooksToFile(catalog);
            System.out.println("✅ Final book data saved successfully!");
            
            // Background tasks stop karo
            System.out.println("✅ Cleanup completed successfully!");
            
        } catch (Exception e) {
            System.out.println("❌ Error during cleanup: " + e.getMessage());
        }
    }
    
    // Get thread status method
    public String getBackgroundTaskStatus() {
        if (overdueThread == null) {
            return "Not started";
        }
        return overdueThread.isAlive() ? "Running" : "Stopped";
    }
    
    // Initial data load karne ka method
    private void loadInitialData() {
        // File se existing data load karo
        List<Book> savedBooks = FileUtility.loadBooksFromFile();
        catalog.addAll(savedBooks);
        
        // Map update karo for fast searching
        for (Book book : catalog) {
            bookMap.put(book.getIsbn(), book);
        }
        
        // Agar file empty hai toh sample data add karo
        if (catalog.isEmpty()) {
            addSampleData();
        }
    }
    
    // Sample data add karne ka method
    private void addSampleData() {
        System.out.println("📖 Adding sample books to catalog...");
        
        // Different types ke books add karo
        Book book1 = new Book("Java Programming", "James Gosling", "1001", 2020);
        Book book2 = new Book("Data Structures", "Robert Lafore", "1002", 2019);
        EBook ebook1 = new EBook("Head First Java", "Kathy Sierra", "1003", 5.2, "PDF");
        PrintedBook pbook1 = new PrintedBook("Effective Java", "Joshua Bloch", "1004", 416, "Good");
        
        // Books ko catalog mein add karo
        addBook(book1);
        addBook(book2);
        addBook(ebook1);
        addBook(pbook1);
        
        System.out.println("✅ Sample books added successfully!");
    }
    
    // ==================== MAIN OPERATIONS ====================
    
    // 1. Add book to catalog
    public void addBook(Book book) {
        // Pehle check karo ISBN already exists toh nahi
        if (bookMap.containsKey(book.getIsbn())) {
            System.out.println("❌ Book with ISBN '" + book.getIsbn() + "' already exists!");
            return;
        }
        
        // Naya book add karo
        catalog.add(book);
        bookMap.put(book.getIsbn(), book);
        
        // File mein save karo
        FileUtility.saveBooksToFile(catalog);
        
        System.out.println("✅ Book added successfully: " + book.getTitle());
    }
    
    // 2. Search books by title (Partial match)
    public List<Book> searchBooks(String title) {
        List<Book> results = new ArrayList<>();
        
        // Har book check karo
        for (Book book : catalog) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                results.add(book);
            }
        }
        
        System.out.println("🔍 Found " + results.size() + " books matching '" + title + "'");
        return results;
    }
    
    // 3. Get book by ISBN (Fast - O(1) complexity)
    public Book getBookByIsbn(String isbn) throws BookNotFoundException {
        Book book = bookMap.get(isbn);
        if (book == null) {
            throw new BookNotFoundException("Book with ISBN '" + isbn + "' not found!");
        }
        return book;
    }
    
    // 4. View all books
    public void viewAllBooks() {
        if (catalog.isEmpty()) {
            System.out.println("📭 No books in catalog!");
            return;
        }
        
        System.out.println("\n📚 === LIBRARY CATALOG (" + catalog.size() + " books) ===");
        for (int i = 0; i < catalog.size(); i++) {
            System.out.println("\nBook #" + (i + 1) + ":");
            catalog.get(i).display();
            System.out.println("─".repeat(40));
        }
    }
    
    // 5. Issue a book
    public void issueBook(String isbn) throws BookNotFoundException {
        Book book = getBookByIsbn(isbn);
        
        if (!book.isAvailable()) {
            throw new BookNotFoundException("Book '" + book.getTitle() + "' is already issued!");
        }
        
        book.issueBook();
        // File update karo
        FileUtility.saveBooksToFile(catalog);
        
        System.out.println("✅ Successfully issued: " + book.getTitle());
    }
    
    // 6. Return a book
    public void returnBook(String isbn) throws BookNotFoundException {
        Book book = getBookByIsbn(isbn);
        
        if (book.isAvailable()) {
            throw new BookNotFoundException("Book '" + book.getTitle() + "' is not issued!");
        }
        
        book.returnBook();
        // File update karo
        FileUtility.saveBooksToFile(catalog);
        
        System.out.println("✅ Successfully returned: " + book.getTitle());
    }
    
    // 7. Get available books only
    public List<Book> getAvailableBooks() {
        List<Book> availableBooks = new ArrayList<>();
        
        for (Book book : catalog) {
            if (book.isAvailable()) {
                availableBooks.add(book);
            }
        }
        
        return availableBooks;
    }
    
    // 8. Get issued books only
    public List<Book> getIssuedBooks() {
        List<Book> issuedBooks = new ArrayList<>();
        
        for (Book book : catalog) {
            if (!book.isAvailable()) {
                issuedBooks.add(book);
            }
        }
        
        return issuedBooks;
    }
    
    // 9. Remove book from catalog
    public void removeBook(String isbn) throws BookNotFoundException {
        Book book = getBookByIsbn(isbn);
        
        catalog.remove(book);
        bookMap.remove(isbn);
        FileUtility.saveBooksToFile(catalog);
        
        System.out.println("🗑️ Book removed: " + book.getTitle());
    }
    
    // ==================== UTILITY METHODS ====================
    
    // Get total book count
    public int getTotalBookCount() {
        return catalog.size();
    }
    
    // Get available book count
    public int getAvailableBookCount() {
        return getAvailableBooks().size();
    }
    
    // Get issued book count
    public int getIssuedBookCount() {
        return getIssuedBooks().size();
    }
    
    // Display catalog statistics
    public void displayStatistics() {
        System.out.println("\n📊 === LIBRARY STATISTICS ===");
        System.out.println("📚 Total Books: " + getTotalBookCount());
        System.out.println("✅ Available Books: " + getAvailableBookCount());
        System.out.println("📖 Issued Books: " + getIssuedBookCount());
        System.out.println("📈 Available Rate: " + 
            String.format("%.1f%%", (getAvailableBookCount() * 100.0 / getTotalBookCount())));
    }
    
    // Search by author
    public List<Book> searchBooksByAuthor(String author) {
        List<Book> results = new ArrayList<>();
        
        for (Book book : catalog) {
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                results.add(book);
            }
        }
        
        System.out.println("👤 Found " + results.size() + " books by author '" + author + "'");
        return results;
    }
}