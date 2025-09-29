package entity;

public abstract class LibraryItem {
    // Protected variables - yeh subclasses mein accessible honge
    protected String title;
    protected String author;
    protected String isbn;
    protected boolean isAvailable;
    
    // Constructor - jab naya LibraryItem banega tab yeh run hoga
    public LibraryItem(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isAvailable = true; // Default: book available hai
    }
    
    // Abstract method - har subclass ko yeh implement karna hoga
    public abstract void display();
    
    // Getters and Setters - variables access karne ke liye
    public String getTitle() { 
        return title; 
    }
    
    public String getAuthor() { 
        return author; 
    }
    
    public String getIsbn() { 
        return isbn; 
    }
    
    public boolean isAvailable() { 
        return isAvailable; 
    }
    
    public void setAvailable(boolean available) { 
        isAvailable = available; 
    }
}