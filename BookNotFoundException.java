package exception;

public class BookNotFoundException extends Exception {
    
    // Add this line to fix the warning
    private static final long serialVersionUID = 1L;
    
    // Default constructor
    public BookNotFoundException() {
        super("Book not found in the library catalog!");
    }
    
    // Constructor with custom message
    public BookNotFoundException(String message) {
        super(message);
    }
    
    // Constructor with custom message and cause
    public BookNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
    
    // Constructor with cause only
    public BookNotFoundException(Throwable cause) {
        super("Book not found in the library catalog!", cause);
    }
}