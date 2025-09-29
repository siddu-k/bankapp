package banksim;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Real Banking Application - Multiple Account Management System
 */
public class BankingApp {
    private static List<Account> accounts = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("🏦 PROFESSIONAL BANKING APPLICATION 🏦");
        System.out.println("=======================================");
        
        boolean running = true;
        
        while (running) {
            displayMainMenu();
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    createNewAccount();
                    break;
                case "2":
                    accessExistingAccount();
                    break;
                case "3":
                    listAllAccounts();
                    break;
                case "4":
                    performInterAccountTransfer();
                    break;
                case "5":
                    displayBankSummary();
                    break;
                case "0":
                    running = false;
                    System.out.println("\n👋 Thank you for using Professional Banking Application!");
                    break;
                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }
            
            if (running) {
                System.out.print("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    private static void displayMainMenu() {
        System.out.println("\n🏪 MAIN MENU");
        System.out.println("=".repeat(40));
        System.out.println("1. 🆕 Create New Account");
        System.out.println("2. 🔑 Access Existing Account");
        System.out.println("3. 📋 List All Accounts");
        System.out.println("4. 🔄 Inter-Account Transfer");
        System.out.println("5. 📊 Bank Summary");
        System.out.println("0. 🚪 Exit");
        System.out.println("=".repeat(40));
        System.out.print("Select an option (0-5): ");
    }
    
    private static void createNewAccount() {
        System.out.println("\n🆕 CREATE NEW ACCOUNT");
        System.out.println("=".repeat(25));
        
        System.out.print("Enter account holder name: ");
        String name = scanner.nextLine().trim();
        
        if (name.isEmpty()) {
            System.out.println("❌ Name cannot be empty.");
            return;
        }
        
        System.out.print("Enter initial deposit (minimum $0): $");
        double initialDeposit = 0;
        
        try {
            initialDeposit = Double.parseDouble(scanner.nextLine().trim());
            if (initialDeposit < 0) {
                System.out.println("⚠️ Invalid amount. Setting to $0.");
                initialDeposit = 0;
            }
        } catch (NumberFormatException e) {
            System.out.println("⚠️ Invalid input. Setting to $0.");
            initialDeposit = 0;
        }
        
        Account newAccount = new Account(name, initialDeposit);
        accounts.add(newAccount);
        
        System.out.println("\n✅ Account created successfully!");
        newAccount.displayAccountInfo();
    }
    
    private static void accessExistingAccount() {
        if (accounts.isEmpty()) {
            System.out.println("\n❌ No accounts exist. Please create an account first.");
            return;
        }
        
        System.out.println("\n🔑 ACCESS EXISTING ACCOUNT");
        System.out.println("=".repeat(30));
        
        listAccountsForSelection();
        System.out.print("Enter account number or press Enter to cancel: ");
        String accountNumber = scanner.nextLine().trim();
        
        if (accountNumber.isEmpty()) {
            return;
        }
        
        Account selectedAccount = findAccount(accountNumber);
        if (selectedAccount != null) {
            manageAccount(selectedAccount);
        } else {
            System.out.println("❌ Account not found.");
        }
    }
    
    private static void listAccountsForSelection() {
        System.out.println("\nAvailable Accounts:");
        System.out.println("-".repeat(50));
        for (Account account : accounts) {
            System.out.printf("%s - %s (Balance: $%.2f)\n",
                account.getAccountNumber(),
                account.getAccountHolderName(),
                account.getBalance());
        }
        System.out.println("-".repeat(50));
    }
    
    private static void listAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("\n❌ No accounts exist.");
            return;
        }
        
        System.out.println("\n📋 ALL ACCOUNTS");
        System.out.println("=".repeat(20));
        
        double totalBalance = 0;
        for (Account account : accounts) {
            account.displayAccountInfo();
            totalBalance += account.getBalance();
        }
        
        System.out.printf("\n💰 Total Bank Balance: $%.2f\n", totalBalance);
        System.out.printf("👥 Total Accounts: %d\n", accounts.size());
    }
    
    private static void manageAccount(Account account) {
        boolean managing = true;
        
        while (managing) {
            System.out.printf("\n🏪 ACCOUNT MANAGEMENT - %s\n", account.getAccountHolderName());
            System.out.println("=".repeat(50));
            System.out.println("1. 💰 Deposit Money");
            System.out.println("2. 💸 Withdraw Money");
            System.out.println("3. 📊 Check Balance");
            System.out.println("4. 📋 Account Information");
            System.out.println("5. 📜 Transaction History");
            System.out.println("6. 📈 Account Summary");
            System.out.println("0. 🔙 Back to Main Menu");
            System.out.println("=".repeat(50));
            System.out.print("Select an option (0-6): ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    performDeposit(account);
                    break;
                case "2":
                    performWithdrawal(account);
                    break;
                case "3":
                    System.out.printf("\n💰 Current Balance: $%.2f\n", account.getBalance());
                    break;
                case "4":
                    account.displayAccountInfo();
                    break;
                case "5":
                    account.displayTransactionHistory();
                    break;
                case "6":
                    account.getAccountSummary();
                    break;
                case "0":
                    managing = false;
                    break;
                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }
        }
    }
    
    private static void performDeposit(Account account) {
        System.out.println("\n💰 DEPOSIT MONEY");
        System.out.println("-".repeat(20));
        System.out.printf("Current Balance: $%.2f\n", account.getBalance());
        System.out.print("Enter deposit amount: $");
        
        try {
            double amount = Double.parseDouble(scanner.nextLine().trim());
            account.deposit(amount);
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid amount format.");
        }
    }
    
    private static void performWithdrawal(Account account) {
        System.out.println("\n💸 WITHDRAW MONEY");
        System.out.println("-".repeat(20));
        System.out.printf("Current Balance: $%.2f\n", account.getBalance());
        System.out.printf("Available for withdrawal: $%.2f\n", 
            Math.max(0, account.getBalance() - account.getMinimumBalance()));
        System.out.print("Enter withdrawal amount: $");
        
        try {
            double amount = Double.parseDouble(scanner.nextLine().trim());
            account.withdraw(amount);
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid amount format.");
        }
    }
    
    private static void performInterAccountTransfer() {
        if (accounts.size() < 2) {
            System.out.println("\n❌ Need at least 2 accounts for transfers.");
            return;
        }
        
        System.out.println("\n🔄 INTER-ACCOUNT TRANSFER");
        System.out.println("=".repeat(30));
        
        System.out.println("From Account:");
        listAccountsForSelection();
        System.out.print("Enter sender account number: ");
        String fromAccountNum = scanner.nextLine().trim();
        
        Account fromAccount = findAccount(fromAccountNum);
        if (fromAccount == null) {
            System.out.println("❌ Sender account not found.");
            return;
        }
        
        System.out.println("\nTo Account:");
        listAccountsForSelection();
        System.out.print("Enter recipient account number: ");
        String toAccountNum = scanner.nextLine().trim();
        
        Account toAccount = findAccount(toAccountNum);
        if (toAccount == null) {
            System.out.println("❌ Recipient account not found.");
            return;
        }
        
        if (fromAccount == toAccount) {
            System.out.println("❌ Cannot transfer to the same account.");
            return;
        }
        
        System.out.printf("Transfer from %s to %s\n", 
            fromAccount.getAccountHolderName(), 
            toAccount.getAccountHolderName());
        System.out.printf("Available balance: $%.2f\n", 
            Math.max(0, fromAccount.getBalance() - fromAccount.getMinimumBalance()));
        System.out.print("Enter transfer amount: $");
        
        try {
            double amount = Double.parseDouble(scanner.nextLine().trim());
            boolean success = fromAccount.transfer(toAccount, amount);
            
            if (success) {
                System.out.println("✅ Transfer completed successfully!");
                System.out.printf("Sender balance: $%.2f\n", fromAccount.getBalance());
                System.out.printf("Recipient balance: $%.2f\n", toAccount.getBalance());
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid amount format.");
        }
    }
    
    private static void displayBankSummary() {
        if (accounts.isEmpty()) {
            System.out.println("\n❌ No accounts exist.");
            return;
        }
        
        System.out.println("\n📊 BANK SUMMARY");
        System.out.println("=".repeat(20));
        
        double totalBalance = 0;
        
        for (Account account : accounts) {
            totalBalance += account.getBalance();
        }
        
        System.out.printf("Total Accounts: %d\n", accounts.size());
        System.out.printf("Total Bank Balance: $%.2f\n", totalBalance);
        System.out.printf("Average Account Balance: $%.2f\n", 
            accounts.isEmpty() ? 0 : totalBalance / accounts.size());
        
        System.out.println("\nAccount Details:");
        System.out.println("-".repeat(60));
        System.out.printf("%-15s %-25s %10s\n", "Account #", "Holder Name", "Balance");
        System.out.println("-".repeat(60));
        
        for (Account account : accounts) {
            System.out.printf("%-15s %-25s $%9.2f\n",
                account.getAccountNumber(),
                account.getAccountHolderName(),
                account.getBalance());
        }
        System.out.println("-".repeat(60));
    }
    
    private static Account findAccount(String accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }
}