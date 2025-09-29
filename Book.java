package entity;

public class Book extends LibraryItem implements BookOperations {
    private int publicationYear;
    
    // Constructor 1 - Basic constructor (Overloading)
    public Book(String title, String author, String isbn) {
        super(title, author, isbn); // Parent class constructor call
    }
    
    // Constructor 2 - Extra parameter ke saath (Overloading)
    public Book(String title, String author, String isbn, int publicationYear) {
        super(title, author, isbn); // Parent constructor call
        this.publicationYear = publicationYear; // Extra property set
    }
    
    // Parent class ka abstract method implement karna
    @Override
    public void display() {
        System.out.println("=== BOOK DETAILS ===");
        System.out.println("Title: " + title); // Inherited from LibraryItem
        System.out.println("Author: " + author); // Inherited from LibraryItem
        System.out.println("ISBN: " + isbn); // Inherited from LibraryItem
        System.out.println("Publication Year: " + publicationYear);
        System.out.println("Available: " + (isAvailable ? "Yes" : "No"));
        System.out.println("====================");
    }
    
    // Interface method implement karna
    @Override
    public void issueBook() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("Book '" + title + "' issued successfully!");
        } else {
            System.out.println("Sorry, book '" + title + "' is not available!");
        }
    }
    
    // Interface method implement karna
    @Override
    public void returnBook() {
        isAvailable = true;
        System.out.println("Book '" + title + "' returned successfully!");
    }
    
    // Getter method
    public int getPublicationYear() { 
        return publicationYear; 
    }
}