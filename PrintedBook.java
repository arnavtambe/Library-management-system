package entity;

public class PrintedBook extends Book {
    // PrintedBook specific properties
    private int numberOfPages;
    private String bookCondition;
    
    // Constructor
    public PrintedBook(String title, String author, String isbn, int numberOfPages, String bookCondition) {
        // Parent class (Book) constructor call
        super(title, author, isbn);
        this.numberOfPages = numberOfPages;
        this.bookCondition = bookCondition;
    }
    
    // Method Overriding
    @Override
    public void display() {
        // Parent class ka display method call karo
        super.display();
        // PrintedBook specific details add karo
        System.out.println("Number of Pages: " + numberOfPages);
        System.out.println("Condition: " + bookCondition);
        System.out.println("Type: Printed Book");
        System.out.println("====================");
    }
    
    // PrintedBook specific methods (optional)
    public int getNumberOfPages() {
        return numberOfPages;
    }
    
    public String getBookCondition() {
        return bookCondition;
    }
}