# 🏦 Bank Account Simulation System

A comprehensive Java-based banking application demonstrating Object-Oriented Programming principles with real interactive functionality.

## 📋 Features

### Core Banking Operations
- ✅ Account creation with unique account numbers
- ✅ Deposit money with validation
- ✅ Withdraw money with minimum balance protection
- ✅ Transfer money between accounts
- ✅ Real-time balance checking
- ✅ Complete transaction history tracking
- ✅ Account summary and reporting

### Advanced Features
- 🔒 **Security**: Input validation and error handling
- 📊 **Transaction Tracking**: Timestamp-based transaction history
- 💰 **Minimum Balance**: Configurable minimum balance enforcement
- 🎯 **Interactive UI**: User-friendly menu-driven interface
- 🔄 **Multiple Accounts**: Professional multi-account management

## 🗂️ File Structure

```
banksim/
├── Account.java          # Main account class with single account operations
├── BankingApp.java       # Professional multi-account banking application
├── Transaction.java      # Transaction record management
└── README.md            # This documentation
```

## 🚀 How to Run

### Option 1: Single Account Management
```bash
# Compile the files
javac banksim/*.java

# Run single account interface
java banksim.Account
```

### Option 2: Professional Banking App (Multiple Accounts)
```bash
# Compile the files
javac banksim/*.java

# Run professional banking application
java banksim.BankingApp
```

## 💡 Usage Examples

### Creating an Account
1. Enter your full name
2. Specify initial deposit amount (minimum $0)
3. Account is created with unique account number

### Banking Operations
- **Deposit**: Add money to your account
- **Withdraw**: Remove money (respects minimum balance)
- **Transfer**: Move money between accounts
- **Balance Check**: View current balance
- **History**: View transaction records

### Sample Interaction Flow
```
🏦 WELCOME TO REAL BANK ACCOUNT SYSTEM 🏦
==========================================

📋 ACCOUNT REGISTRATION
------------------------------
Enter your full name: John Doe
Enter initial deposit amount (minimum $0): $500

✅ Account created successfully!
Account Number    : ACC1001
Account Holder    : John Doe
Current Balance   : $500.00
Minimum Balance   : $100.00
```

## 🎯 Key OOP Concepts Demonstrated

### 1. **Encapsulation**
- Private fields (`balance`, `accountNumber`, `transactionHistory`)
- Public methods for controlled access
- Data validation and protection

### 2. **Object-Oriented Design**
- Separate classes for different responsibilities
- `Account` class for account operations
- `Transaction` class for transaction records
- `BankingApp` class for application management

### 3. **Real-world Modeling**
- Account number generation
- Transaction timestamping
- Balance validation
- Minimum balance enforcement

### 4. **Error Handling**
- Input validation for amounts
- Insufficient funds checking
- Invalid operation prevention
- User-friendly error messages

## 🔧 Technical Implementation

### Account Class Features
```java
// Core properties
private String accountNumber;        // Unique identifier
private String accountHolderName;    // Account owner
private double balance;              // Current balance
private List<Transaction> history;   // Transaction records
private double minimumBalance;       // Minimum required balance

// Core operations
public boolean deposit(double amount)
public boolean withdraw(double amount)  
public boolean transfer(Account recipient, double amount)
```

### Transaction Tracking
- Every operation is recorded with timestamp
- Transaction types: DEPOSIT, WITHDRAWAL, TRANSFER_IN, TRANSFER_OUT
- Balance after each transaction is stored
- Formatted display of transaction history

## 🛡️ Security Features

1. **Input Validation**: All user inputs are validated
2. **Balance Protection**: Minimum balance enforcement
3. **Overdraft Prevention**: Cannot withdraw more than available
4. **Error Recovery**: Graceful handling of invalid operations
5. **Data Encapsulation**: Direct access to sensitive data prevented

## 📊 Sample Output Features

### Account Information Display
```
==================================================
         ACCOUNT INFORMATION
==================================================
Account Number    : ACC1001
Account Holder    : John Doe
Current Balance   : $750.00
Minimum Balance   : $100.00
Total Transactions: 5
==================================================
```

### Transaction History
```
======================================================================
                    TRANSACTION HISTORY
======================================================================
1. [2025-09-29 10:30:45] DEPOSIT: $500.00 - Initial deposit (Balance: $500.00)
2. [2025-09-29 10:32:15] DEPOSIT: $250.00 - Cash deposit (Balance: $750.00)
3. [2025-09-29 10:35:22] WITHDRAWAL: $100.00 - Cash withdrawal (Balance: $650.00)
======================================================================
```

## 🎮 Interactive Menus

Both applications provide intuitive menu-driven interfaces:

- **Single Account**: Focus on individual account operations
- **Multi-Account**: Professional bank management with multiple accounts
- **Real-time Feedback**: Immediate confirmation of operations
- **Error Messages**: Clear guidance when operations fail

## 🔄 Real-world Scenarios Supported

1. **Personal Banking**: Individual account management
2. **Family Banking**: Multiple family member accounts
3. **Small Business**: Basic business account operations
4. **Educational**: Learning banking operations safely

## 📈 Learning Outcomes

By using this system, you'll understand:
- Java OOP principles in practice
- Real-world software design patterns
- User input handling and validation
- Data persistence simulation
- Professional application structure
- Banking domain modeling

## 🤝 Contributing

This is an educational project demonstrating:
- Clean code practices
- Object-oriented design
- User interface design
- Real-world problem solving

Feel free to extend with additional features like:
- Account types (Savings, Checking)
- Interest calculations
- Account statements
- Database integration
- GUI interface

---

**Made with ❤️ for learning Java OOP concepts through real-world banking simulation.**