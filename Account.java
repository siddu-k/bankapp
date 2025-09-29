package banksim;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Account class representing a bank account with comprehensive transaction management
 */
public class Account {
    // Private fields (encapsulation)
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private List<Transaction> transactionHistory;
    private double minimumBalance;
    
    // Static counter for generating unique account numbers
    private static int accountCounter = 1000;
    
    // Constructor with account holder name and initial deposit
    public Account(String accountHolderName, double initialDeposit) {
        this.accountNumber = "ACC" + (++accountCounter);
        this.accountHolderName = accountHolderName;
        this.balance = initialDeposit >= 0 ? initialDeposit : 0;
        this.transactionHistory = new ArrayList<>();
        this.minimumBalance = 100.0; // Minimum balance requirement
        
        // Record initial deposit if provided
        if (initialDeposit > 0) {
            transactionHistory.add(new Transaction("DEPOSIT", initialDeposit, 
                "Initial deposit - Account opening", this.balance));
        }
    }
    
    // Constructor with just account holder name (zero initial balance)
    public Account(String accountHolderName) {
        this(accountHolderName, 0.0);
    }
    
    // Getter methods
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getAccountHolderName() {
        return accountHolderName;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public double getMinimumBalance() {
        return minimumBalance;
    }
    
    // Setter for minimum balance (only accessible by bank)
    public void setMinimumBalance(double minimumBalance) {
        this.minimumBalance = minimumBalance;
    }
    
    /**
     * Deposit money into the account
     * @param amount Amount to deposit
     * @return true if deposit successful, false otherwise
     */
    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Invalid deposit amount. Amount must be positive.");
            return false;
        }
        
        double previousBalance = this.balance;
        this.balance += amount;
        
        // Record transaction
        Transaction transaction = new Transaction("DEPOSIT", amount, 
            "Cash deposit", this.balance);
        transactionHistory.add(transaction);
        
        System.out.printf("✅ Successfully deposited $%.2f\n", amount);
        System.out.printf("Previous Balance: $%.2f | New Balance: $%.2f\n", 
            previousBalance, this.balance);
        
        return true;
    }
    
    /**
     * Withdraw money from the account
     * @param amount Amount to withdraw
     * @return true if withdrawal successful, false otherwise
     */
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Invalid withdrawal amount. Amount must be positive.");
            return false;
        }
        
        if (amount > this.balance) {
            System.out.printf("❌ Insufficient funds. Available balance: $%.2f\n", this.balance);
            return false;
        }
        
        if ((this.balance - amount) < this.minimumBalance) {
            System.out.printf("❌ Cannot withdraw. Minimum balance of $%.2f must be maintained.\n", 
                this.minimumBalance);
            System.out.printf("Maximum withdrawal allowed: $%.2f\n", 
                this.balance - this.minimumBalance);
            return false;
        }
        
        double previousBalance = this.balance;
        this.balance -= amount;
        
        // Record transaction
        Transaction transaction = new Transaction("WITHDRAWAL", amount, 
            "Cash withdrawal", this.balance);
        transactionHistory.add(transaction);
        
        System.out.printf("✅ Successfully withdrew $%.2f\n", amount);
        System.out.printf("Previous Balance: $%.2f | New Balance: $%.2f\n", 
            previousBalance, this.balance);
        
        return true;
    }
    
    /**
     * Transfer money to another account
     * @param recipientAccount Target account
     * @param amount Amount to transfer
     * @return true if transfer successful, false otherwise
     */
    public boolean transfer(Account recipientAccount, double amount) {
        if (amount <= 0) {
            System.out.println("❌ Invalid transfer amount. Amount must be positive.");
            return false;
        }
        
        if (recipientAccount == null) {
            System.out.println("❌ Invalid recipient account.");
            return false;
        }
        
        if (recipientAccount == this) {
            System.out.println("❌ Cannot transfer to the same account.");
            return false;
        }
        
        // Check if withdrawal is possible
        if (amount > this.balance) {
            System.out.printf("❌ Insufficient funds for transfer. Available balance: $%.2f\n", this.balance);
            return false;
        }
        
        if ((this.balance - amount) < this.minimumBalance) {
            System.out.printf("❌ Cannot transfer. Minimum balance of $%.2f must be maintained.\n", 
                this.minimumBalance);
            return false;
        }
        
        // Perform transfer
        this.balance -= amount;
        recipientAccount.balance += amount;
        
        // Record transactions for both accounts
        Transaction senderTransaction = new Transaction("TRANSFER_OUT", amount, 
            "Transfer to " + recipientAccount.getAccountNumber(), this.balance);
        this.transactionHistory.add(senderTransaction);
        
        Transaction recipientTransaction = new Transaction("TRANSFER_IN", amount, 
            "Transfer from " + this.accountNumber, recipientAccount.balance);
        recipientAccount.transactionHistory.add(recipientTransaction);
        
        System.out.printf("✅ Successfully transferred $%.2f to %s\n", 
            amount, recipientAccount.getAccountHolderName());
        
        return true;
    }
    
    /**
     * Display account information
     */
    public void displayAccountInfo() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("         ACCOUNT INFORMATION");
        System.out.println("=".repeat(50));
        System.out.printf("Account Number    : %s\n", accountNumber);
        System.out.printf("Account Holder    : %s\n", accountHolderName);
        System.out.printf("Current Balance   : $%.2f\n", balance);
        System.out.printf("Minimum Balance   : $%.2f\n", minimumBalance);
        System.out.printf("Total Transactions: %d\n", transactionHistory.size());
        System.out.println("=".repeat(50));
    }
    
    /**
     * Display transaction history
     */
    public void displayTransactionHistory() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("                    TRANSACTION HISTORY");
        System.out.println("=".repeat(70));
        
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for (int i = transactionHistory.size() - 1; i >= 0; i--) {
                System.out.printf("%d. %s\n", transactionHistory.size() - i, 
                    transactionHistory.get(i));
            }
        }
        System.out.println("=".repeat(70));
    }
    
    /**
     * Display recent transactions (last 5)
     */
    public void displayRecentTransactions() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("                 RECENT TRANSACTIONS (Last 5)");
        System.out.println("=".repeat(70));
        
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            int startIndex = Math.max(0, transactionHistory.size() - 5);
            for (int i = transactionHistory.size() - 1; i >= startIndex; i--) {
                System.out.printf("%d. %s\n", transactionHistory.size() - i, 
                    transactionHistory.get(i));
            }
        }
        System.out.println("=".repeat(70));
    }
    
    /**
     * Get account summary
     */
    public void getAccountSummary() {
        double totalDeposits = 0;
        double totalWithdrawals = 0;
        int depositCount = 0;
        int withdrawalCount = 0;
        
        for (Transaction transaction : transactionHistory) {
            switch (transaction.getType()) {
                case "DEPOSIT":
                case "TRANSFER_IN":
                    totalDeposits += transaction.getAmount();
                    depositCount++;
                    break;
                case "WITHDRAWAL":
                case "TRANSFER_OUT":
                    totalWithdrawals += transaction.getAmount();
                    withdrawalCount++;
                    break;
            }
        }
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("         ACCOUNT SUMMARY");
        System.out.println("=".repeat(50));
        System.out.printf("Account Holder    : %s\n", accountHolderName);
        System.out.printf("Account Number    : %s\n", accountNumber);
        System.out.printf("Current Balance   : $%.2f\n", balance);
        System.out.println("-".repeat(30));
        System.out.printf("Total Deposits    : $%.2f (%d transactions)\n", totalDeposits, depositCount);
        System.out.printf("Total Withdrawals : $%.2f (%d transactions)\n", totalWithdrawals, withdrawalCount);
        System.out.printf("Net Amount        : $%.2f\n", totalDeposits - totalWithdrawals);
        System.out.println("=".repeat(50));
    }
    
    /**
     * Interactive banking menu
     */
    public void interactiveBanking() {
        Scanner scanner = new Scanner(System.in);
        int choice;
        
        try {
            do {
            System.out.println("\n" + "=".repeat(40));
            System.out.println("        BANK ACCOUNT MENU");
            System.out.println("=".repeat(40));
            System.out.println("1. View Account Information");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. View Transaction History");
            System.out.println("5. View Recent Transactions");
            System.out.println("6. Account Summary");
            System.out.println("0. Exit");
            System.out.println("=".repeat(40));
            System.out.print("Enter your choice: ");
            
            choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    displayAccountInfo();
                    break;
                case 2:
                    System.out.print("Enter deposit amount: $");
                    double depositAmount = scanner.nextDouble();
                    deposit(depositAmount);
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: $");
                    double withdrawAmount = scanner.nextDouble();
                    withdraw(withdrawAmount);
                    break;
                case 4:
                    displayTransactionHistory();
                    break;
                case 5:
                    displayRecentTransactions();
                    break;
                case 6:
                    getAccountSummary();
                    break;
                case 0:
                    System.out.println("Thank you for using our banking system!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);
        } finally {
            scanner.close();
        }
    }
    
    /**
     * Main method - Real Interactive Bank Account System
     */
    public static void main(String[] args) {
        Scanner mainScanner = new Scanner(System.in);
        
        try {
            System.out.println("🏦 WELCOME TO REAL BANK ACCOUNT SYSTEM 🏦");
            System.out.println("==========================================");
            
            // Account creation process
            System.out.println("\n📋 ACCOUNT REGISTRATION");
            System.out.println("-".repeat(30));
            System.out.print("Enter your full name: ");
            String holderName = mainScanner.nextLine().trim();
            
            if (holderName.isEmpty()) {
                holderName = "Account Holder";
            }
            
            System.out.print("Enter initial deposit amount (minimum $0): $");
            double initialDeposit = 0;
            try {
                initialDeposit = Double.parseDouble(mainScanner.nextLine().trim());
                if (initialDeposit < 0) {
                    System.out.println("⚠️ Invalid amount. Setting initial deposit to $0.");
                    initialDeposit = 0;
                }
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Invalid input. Setting initial deposit to $0.");
                initialDeposit = 0;
            }
            
            // Create account
            Account userAccount = new Account(holderName, initialDeposit);
            
            System.out.println("\n✅ Account created successfully!");
            userAccount.displayAccountInfo();
            
            // Main banking loop
            boolean continueTransactions = true;
            
            while (continueTransactions) {
                System.out.println("\n🏪 MAIN BANKING MENU");
                System.out.println("=".repeat(40));
                System.out.println("1. 💰 Deposit Money");
                System.out.println("2. 💸 Withdraw Money");
                System.out.println("3. 📊 Check Balance");
                System.out.println("4. 📋 Account Information");
                System.out.println("5. 📜 Transaction History");
                System.out.println("6. 📈 Account Summary");
                System.out.println("7. 🔄 Transfer Money (Demo)");
                System.out.println("8. ⚙️  Change Minimum Balance");
                System.out.println("0. 🚪 Exit");
                System.out.println("=".repeat(40));
                System.out.print("Select an option (0-8): ");
                
                String choice = mainScanner.nextLine().trim();
                
                switch (choice) {
                    case "1":
                        performDeposit(userAccount, mainScanner);
                        break;
                    case "2":
                        performWithdrawal(userAccount, mainScanner);
                        break;
                    case "3":
                        System.out.printf("\n💰 Current Balance: $%.2f\n", userAccount.getBalance());
                        break;
                    case "4":
                        userAccount.displayAccountInfo();
                        break;
                    case "5":
                        displayTransactionMenu(userAccount, mainScanner);
                        break;
                    case "6":
                        userAccount.getAccountSummary();
                        break;
                    case "7":
                        performTransferDemo(userAccount, mainScanner);
                        break;
                    case "8":
                        changeMinimumBalance(userAccount, mainScanner);
                        break;
                    case "0":
                        continueTransactions = false;
                        System.out.println("\n👋 Thank you for using our banking system!");
                        System.out.println("Your final account summary:");
                        userAccount.getAccountSummary();
                        break;
                    default:
                        System.out.println("❌ Invalid choice. Please select a number from 0-8.");
                }
                
                if (continueTransactions) {
                    System.out.print("\nPress Enter to continue...");
                    mainScanner.nextLine();
                }
            }
            
        } finally {
            mainScanner.close();
        }
    }
    
    /**
     * Handle deposit operations
     */
    private static void performDeposit(Account account, Scanner scanner) {
        System.out.println("\n� DEPOSIT MONEY");
        System.out.println("-".repeat(20));
        System.out.printf("Current Balance: $%.2f\n", account.getBalance());
        System.out.print("Enter deposit amount: $");
        
        try {
            double amount = Double.parseDouble(scanner.nextLine().trim());
            account.deposit(amount);
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid amount format. Please enter a valid number.");
        }
    }
    
    /**
     * Handle withdrawal operations
     */
    private static void performWithdrawal(Account account, Scanner scanner) {
        System.out.println("\n💸 WITHDRAW MONEY");
        System.out.println("-".repeat(20));
        System.out.printf("Current Balance: $%.2f\n", account.getBalance());
        System.out.printf("Minimum Balance: $%.2f\n", account.getMinimumBalance());
        System.out.printf("Available for withdrawal: $%.2f\n", 
            Math.max(0, account.getBalance() - account.getMinimumBalance()));
        System.out.print("Enter withdrawal amount: $");
        
        try {
            double amount = Double.parseDouble(scanner.nextLine().trim());
            account.withdraw(amount);
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid amount format. Please enter a valid number.");
        }
    }
    
    /**
     * Display transaction history menu
     */
    private static void displayTransactionMenu(Account account, Scanner scanner) {
        System.out.println("\n📜 TRANSACTION HISTORY OPTIONS");
        System.out.println("-".repeat(35));
        System.out.println("1. View All Transactions");
        System.out.println("2. View Recent Transactions (Last 5)");
        System.out.print("Choose option (1-2): ");
        
        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1":
                account.displayTransactionHistory();
                break;
            case "2":
                account.displayRecentTransactions();
                break;
            default:
                System.out.println("❌ Invalid choice. Showing recent transactions.");
                account.displayRecentTransactions();
        }
    }
    
    /**
     * Demonstrate transfer functionality
     */
    private static void performTransferDemo(Account account, Scanner scanner) {
        System.out.println("\n🔄 TRANSFER MONEY (DEMO)");
        System.out.println("-".repeat(25));
        System.out.println("This demo creates a temporary account for transfer demonstration.");
        System.out.print("Enter recipient name: ");
        String recipientName = scanner.nextLine().trim();
        
        if (recipientName.isEmpty()) {
            recipientName = "Demo Recipient";
        }
        
        Account recipientAccount = new Account(recipientName, 100.0);
        System.out.printf("✅ Created demo account for %s with $100.00 balance\n", recipientName);
        
        System.out.printf("Your Balance: $%.2f\n", account.getBalance());
        System.out.print("Enter transfer amount: $");
        
        try {
            double amount = Double.parseDouble(scanner.nextLine().trim());
            boolean success = account.transfer(recipientAccount, amount);
            
            if (success) {
                System.out.printf("Recipient's new balance: $%.2f\n", recipientAccount.getBalance());
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid amount format. Please enter a valid number.");
        }
    }
    
    /**
     * Change minimum balance setting
     */
    private static void changeMinimumBalance(Account account, Scanner scanner) {
        System.out.println("\n⚙️ CHANGE MINIMUM BALANCE");
        System.out.println("-".repeat(30));
        System.out.printf("Current minimum balance: $%.2f\n", account.getMinimumBalance());
        System.out.printf("Your current balance: $%.2f\n", account.getBalance());
        System.out.print("Enter new minimum balance: $");
        
        try {
            double newMinBalance = Double.parseDouble(scanner.nextLine().trim());
            
            if (newMinBalance < 0) {
                System.out.println("❌ Minimum balance cannot be negative.");
            } else if (newMinBalance > account.getBalance()) {
                System.out.println("❌ Minimum balance cannot exceed current balance.");
            } else {
                account.setMinimumBalance(newMinBalance);
                System.out.printf("✅ Minimum balance updated to $%.2f\n", newMinBalance);
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid amount format. Please enter a valid number.");
        }
    }
}
