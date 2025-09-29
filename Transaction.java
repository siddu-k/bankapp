package banksim;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Transaction class to represent individual bank transactions
 */
public class Transaction {
    private String type; // DEPOSIT, WITHDRAWAL, TRANSFER
    private double amount;
    private LocalDateTime timestamp;
    private String description;
    private double balanceAfterTransaction;
    
    // Constructor
    public Transaction(String type, double amount, String description, double balanceAfterTransaction) {
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.balanceAfterTransaction = balanceAfterTransaction;
        this.timestamp = LocalDateTime.now();
    }
    
    // Getters
    public String getType() {
        return type;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public String getDescription() {
        return description;
    }
    
    public double getBalanceAfterTransaction() {
        return balanceAfterTransaction;
    }
    
    // Format transaction for display
    public String getFormattedTimestamp() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return timestamp.format(formatter);
    }
    
    @Override
    public String toString() {
        return String.format("[%s] %s: $%.2f - %s (Balance: $%.2f)",
            getFormattedTimestamp(), type, amount, description, balanceAfterTransaction);
    }
}