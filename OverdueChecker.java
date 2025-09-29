package utility;

import entity.Book;
import service.LibraryService;
import java.util.List;
import java.util.Random;

public class OverdueChecker implements Runnable {
    private LibraryService libraryService;
    private volatile boolean running = true;
    private Random random = new Random();
    
    // Constructor
    public OverdueChecker(LibraryService libraryService) {
        this.libraryService = libraryService;
    }
    
    // Run method - yeh thread ke start hone par automatically call hoga
    @Override
    public void run() {
        System.out.println("🔄 Overdue Checker thread started...");
        
        int checkCount = 0;
        
        // Infinite loop - thread continuously kaam karega
        while (running) {
            try {
                // 30 seconds wait karo
                Thread.sleep(30000); // 30000 milliseconds = 30 seconds
                
                checkCount++;
                System.out.println("\n📋 === BACKGROUND OVERDUE CHECK #" + checkCount + " ===");
                
                // Overdue checking simulation
                performOverdueCheck();
                
            } catch (InterruptedException e) {
                System.out.println("⏹️ Overdue Checker thread interrupted.");
                break;
            } catch (Exception e) {
                System.out.println("❌ Error in Overdue Checker: " + e.getMessage());
            }
        }
        
        System.out.println("🛑 Overdue Checker thread stopped.");
    }
    
    // Overdue check logic
    private void performOverdueCheck() {
        try {
            // Issued books get karo
            List<Book> issuedBooks = libraryService.getIssuedBooks();
            
            if (issuedBooks.isEmpty()) {
                System.out.println("ℹ️ No issued books to check for overdue.");
                return;
            }
            
            System.out.println("🔍 Checking " + issuedBooks.size() + " issued books for overdue...");
            
            // Har issued book check karo
            for (Book book : issuedBooks) {
                // Random simulation - 20% chance book overdue hai
                if (random.nextInt(100) < 20) { // 20% probability
                    System.out.println("⚠️ OVERDUE ALERT: '" + book.getTitle() + "' is overdue!");
                    sendOverdueNotification(book);
                }
            }
            
            // System health check bhi karo
            performSystemHealthCheck();
            
        } catch (Exception e) {
            System.out.println("❌ Error during overdue check: " + e.getMessage());
        }
    }
    
    // Overdue notification send karo
    private void sendOverdueNotification(Book book) {
        // Yahan actual notification logic aayegi
        // Abhi ke liye simulation
        
        String[] messages = {
            "Please return '" + book.getTitle() + "' as soon as possible.",
            "Reminder: '" + book.getTitle() + "' is overdue. Fine may apply.",
            "Urgent: Return '" + book.getTitle() + "' to avoid penalties."
        };
        
        String message = messages[random.nextInt(messages.length)];
        System.out.println("📧 NOTIFICATION: " + message);
        
        // Fine calculation simulate karo
        double fine = calculateFine();
        if (fine > 0) {
            System.out.println("💰 Calculated fine: ₹" + fine);
        }
    }
    
    // Fine calculation simulation
    private double calculateFine() {
        // Random fine between 10 and 100 rupees
        double fine = 10 + (random.nextDouble() * 90);
        return Math.round(fine * 100.0) / 100.0; // 2 decimal places
    }
    
    // System health check
    private void performSystemHealthCheck() {
        try {
            int totalBooks = libraryService.getTotalBookCount();
            int availableBooks = libraryService.getAvailableBookCount();
            int issuedBooks = libraryService.getIssuedBookCount();
            
            System.out.println("🏥 SYSTEM HEALTH CHECK:");
            System.out.println("   Total Books: " + totalBooks);
            System.out.println("   Available: " + availableBooks);
            System.out.println("   Issued: " + issuedBooks);
            
            // Health status determine karo
            if (totalBooks == 0) {
                System.out.println("   ❗ STATUS: No books in catalog!");
            } else if (issuedBooks > totalBooks * 0.8) {
                System.out.println("   ⚠️ STATUS: High issuance rate (" + 
                    String.format("%.1f", (issuedBooks * 100.0 / totalBooks)) + "% books issued)");
            } else {
                System.out.println("   ✅ STATUS: System healthy");
            }
            
        } catch (Exception e) {
            System.out.println("❌ Error in health check: " + e.getMessage());
        }
    }
    
    // Thread stop karne ka method
    public void stop() {
        this.running = false;
        System.out.println("🛑 Stopping Overdue Checker...");
    }
    
    // Thread pause/resume methods
    public void pause() {
        System.out.println("⏸️ Overdue Checker paused temporarily");
    }
    
    public void resume() {
        System.out.println("▶️ Overdue Checker resumed");
    }
    
    // Thread status check
    public boolean isRunning() {
        return running;
    }
}