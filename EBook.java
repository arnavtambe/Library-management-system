package entity;

public class EBook extends Book {
    // EBook specific properties
    private double fileSize; // in MB
    private String format;
    
    // Constructor
    public EBook(String title, String author, String isbn, double fileSize, String format) {
        // Parent class (Book) constructor call
        super(title, author, isbn);
        this.fileSize = fileSize;
        this.format = format;
    }
    
    // Method Overriding - Parent class ka display method modify karna
    @Override
    public void display() {
        // Parent class ka display method call karo
        super.display();
        // EBook specific details add karo
        System.out.println("File Size: " + fileSize + " MB");
        System.out.println("Format: " + format);
        System.out.println("Type: E-Book");
        System.out.println("====================");
    }
    
    // EBook specific methods (optional)
    public double getFileSize() {
        return fileSize;
    }
    
    public String getFormat() {
        return format;
    }
}