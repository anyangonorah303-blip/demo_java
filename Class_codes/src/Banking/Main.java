package Banking;

public class Main {
    public static void main(String[] args) {

        // Creating objects using constructors
        BankAccount acc1 = new BankAccount("ACC-2007", "Norah Anyango", "Savings", 12000);
        BankAccount acc2 = new BankAccount(); // default constructor

        // Modifying attributes using setters
        acc2.setAccountNumber("ACC-2008");
        acc2.setAccountHolder("Alexa Vanni");
        acc2.setAccountType("Current");

        // Accessing information using getters
        System.out.println("Account 1 holder: " + acc1.getAccountHolder());
        System.out.println("Account 1 number: " + acc1.getAccountNumber());
        System.out.println("Account 1 balance: " + acc1.getBalance());
        System.out.println("Account 2 type: " + acc2.getAccountType());

        acc1.displayAccountDetails();
        acc2.displayAccountDetails();

        // Depositing and withdrawing
        acc1.deposit(3500);
        acc1.withdraw(2000);
        acc2.deposit(15000);

        // Handling invalid transactions
        try { acc1.deposit(-800); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }

        try { acc1.withdraw(0); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }

        try { acc2.withdraw(90000); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }

        try { new BankAccount("", "Mary Wanjiku", "Savings", 100); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }

        try { new BankAccount("ACC-2009", "Mary Wanjiku", "Savings", -250); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }

        // Final state
        acc1.displayAccountDetails();
        acc2.displayAccountDetails();
    }
}
