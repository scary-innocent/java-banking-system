import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Bank bank = new Bank();
        Customer customer = new Customer("CUS001", "John", "john@gmail.com", "08012345678");
        bank.addCustomer(customer);
        Account account = new Account("ACC001", "Savings", 0.0, "Active");
        bank.addAccountToCustomer("CUS001", account);
        System.out.println(customer.getAccounts().size());

        Account account2 = new Account("ACC002", "Savings", 25000, "Active");
        bank.addAccountToCustomer("CUS001", account2);
        System.out.println(customer.getAccounts().size());


        Customer customer2 = new Customer("CUS002", "Peter", "peter@gmail.com", "08098765432");
        bank.addCustomer(customer2);
        Account account3 = new Account("ACC003", "Savings", 10000, "Active");
        bank.addAccountToCustomer("CUS002", account3);

        System.out.println(customer.getAccounts().size());
        System.out.println(customer2.getAccounts().size());


        Account duplicateAccount = new Account("ACC001", "Savings", 5000, "Active");

        System.out.println(bank.addAccountToCustomer("CUS002", duplicateAccount));
        System.out.println(customer2.getAccounts().size());


        

        //Account account = new Account("ACC001", "Savings", 0.0, "Active");

        account.deposit(50000);
        System.out.println(account.getBalance());
        System.out.println(account.getTransactions().size());

        account.withdraw(10000);
        System.out.println(account.getBalance());
        System.out.println(account.getTransactions().size());

        account.withdraw(100000);
        System.out.println(account.getTransactions().size());
        // Displaying transaction details
        System.out.println("========== TRANSACTION HISTORY ==========");
        for (Transaction transaction : account.getTransactions()) {
            System.out.println("Transaction ID: " + transaction.getTransactionId());
            System.out.println("Transaction Type: " + transaction.getTransactionType());
            System.out.println("Amount: " + transaction.getAmount());
            System.out.println("Timestamp: " + transaction.getTimestamp());
            System.out.println("Description: " + transaction.getDescription());
            System.out.println("----------------------------------------");
            
        }

        Scanner scanner = new Scanner(System.in);
        ArrayList<String> transactions = new ArrayList<>();

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("Hello, " + name + "! Welcome to our Bank");

        System.out.print("Enter your email: ");
        String email = scanner.nextLine();

        System.out.print("Enter your phone number: ");
        String phoneNumber = scanner.nextLine();

        Customer customer1 = new Customer(
        "C001",
        name,
        email,
        phoneNumber
        );

        System.out.print("Enter your Initial deposit: ");
        double balance = scanner.nextDouble();

        System.out.print("Enter amount to deposit: ");
        double deposit = scanner.nextDouble();
        balance += deposit;
        // Menu Section
        int choice = 0;
        while (choice !=5) {
            System.out.println("WELCOME TO EBUBE BANK");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");

            System.out.println("Choose an option");
            choice = scanner.nextInt();

            switch (choice) {
                case 1: 
                System.out.println("Checking account balance");
                System.out.println("Current balance: " + balance);
                break;

                case 2:
                // Validating deposit
                System.out.println("Enter deposit amount");
                double depositAmount = scanner.nextDouble();
                if (depositAmount > 0) {
                    balance = balance + depositAmount;
                     System.out.println("Deposit Successful");
                     transactions.add("Deposit: " + depositAmount);
                    System.out.println("New balance: " + balance);
                } else {
                    System.out.println("Add more money joor");
                }
                break;

                case 3: 
                System.out.println("Enter withdrawal amount");
                double amount = scanner.nextDouble();
                // Checks if the user is trying to reap more than he/she sows and validating withdrawals
                if (amount <= 0) {
                    System.out.println("error");
                } else if (amount > balance) {
                    System.out.println("Insufficient Ego");
                } else {
                  balance = balance - amount;
                  System.out.println("Transaction Successful");
                  transactions.add("Withdrawal: " + amount);
                  System.out.println("Remaining balance: " + balance);

                }
                break;

                case 4:
                // Transaction History
                System.out.println("Transaction History");

                for (String transaction : transactions) {
                    System.out.println(transaction);
                }  
                break;
                // EXIT
                case 5:
                System.out.println("Thanks for banking with EBUBE BANK, we wish to see you again");
                break;

            }
        }
        scanner.close();
        System.out.println("\nCUSTOMER INFORMATION");
        System.out.println("Customer ID: " + customer1.getCustomerId());
        System.out.println("Customer Name: " + customer1.getName());
        System.out.println("Customer Email: " + customer1.getEmail());
        System.out.println("Phone Number: " + customer1.getPhoneNumber());
     
        System.out.println("Account Holder: " + name);
        System.out.println("Initial Balance: " + balance);
        System.out.println("Updated Additional Deposit: " + deposit);
        System.out.println("Updated Balance: " + balance);
        
    }
}