package utility;

import entity.Book;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileUtility {
    // Constant for file name
    private static final String FILE_NAME = "library_data.txt";
    
    // Method to save books to file
    public static void saveBooksToFile(List<Book> books) {
        // Try-with-resources - automatically close the writer
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            
            // Har book ki details file mein write karo
            for (Book book : books) {
                // Comma separated format mein data save karo
                writer.println(book.getTitle() + "," + 
                              book.getAuthor() + "," + 
                              book.getIsbn() + "," + 
                              book.isAvailable());
            }
            System.out.println("✅ Books saved to file successfully! Total books: " + books.size());
            
        } catch (IOException e) {
            // Exception handle karo
            System.out.println("❌ Error saving books to file: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // Method to load books from file
    public static List<Book> loadBooksFromFile() {
        List<Book> books = new ArrayList<>();
        
        // Pehle check karo file exists karti hai ya nahi
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("ℹ️ No existing data file found. Starting with empty catalog.");
            return books; // Empty list return karo
        }
        
        // Try-with-resources - automatically close the reader
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            int loadedCount = 0;
            
            // File ki har line read karo
            while ((line = reader.readLine()) != null) {
                // Line ko comma se separate karo
                String[] parts = line.split(",");
                
                // Check karo valid data hai
                if (parts.length == 4) {
                    // New book object create karo
                    Book book = new Book(parts[0], parts[1], parts[2]);
                    book.setAvailable(Boolean.parseBoolean(parts[3]));
                    books.add(book);
                    loadedCount++;
                }
            }
            System.out.println("✅ Books loaded from file successfully! Loaded: " + loadedCount + " books");
            
        } catch (IOException e) {
            // Exception handle karo
            System.out.println("❌ Error loading books from file: " + e.getMessage());
            e.printStackTrace();
        }
        
        return books;
    }
    
    // Additional method: Check if file exists
    public static boolean dataFileExists() {
        return new File(FILE_NAME).exists();
    }
    
    // Additional method: Delete data file (for testing)
    public static void deleteDataFile() {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            if (file.delete()) {
                System.out.println("✅ Data file deleted successfully!");
            } else {
                System.out.println("❌ Failed to delete data file!");
            }
        }
    }
}