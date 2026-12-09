package Banking;

public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private String accountType; // "Savings" or "Current"
    private double balance;

    public BankAccount() {
        this.accountNumber = "UNASSIGNED";
        this.accountHolder = "UNKNOWN";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    public BankAccount(String accountNumber, String accountHolder,
                       String accountType, double initialBalance) {
        setAccountNumber(accountNumber);
        setAccountHolder(accountHolder);
        setAccountType(accountType);
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.balance = initialBalance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public String getAccountType()   { return accountType; }
    public double getBalance()       { return balance; }

    public void setAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        this.accountNumber = accountNumber.trim();
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty.");
        }
        this.accountHolder = accountHolder.trim();
    }

    public void setAccountType(String accountType) {
        if (accountType == null ||
            !(accountType.equalsIgnoreCase("Savings") || accountType.equalsIgnoreCase("Current"))) {
            throw new IllegalArgumentException("Account type must be Savings or Current.");
        }
        this.accountType = accountType.equalsIgnoreCase("Savings") ? "Savings" : "Current";
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive.");
        }
        balance += amount;
        System.out.println("Deposited " + amount + ". New balance: " + balance);
    }


    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal must be positive.");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds. Available balance: " + balance);
        }
        balance -= amount;
        System.out.println("Withdrew " + amount + ". New balance: " + balance);
    }

   
    public void displayAccountDetails() {
        System.out.println("----------------------------");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + accountType);
        System.out.println("Balance        : " + balance);
        System.out.println("----------------------------");
    }

}
