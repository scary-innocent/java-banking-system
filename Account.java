import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class Account {
    private String accountNumber;
    private String accountType;
    private double balance;
    private String accountStatus;
    private ArrayList<Transaction> transactions = new ArrayList<>();


    public Account(String accountNumber, String accountType, double balance, String accountStatus) {
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
        this.accountStatus = accountStatus;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
    public String getAccountType() {
        return accountType;
    }
    public double getBalance() {
        return balance;
    }
    public String getAccountStatus() {
        return accountStatus;
    }
    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }
    // Deposit and Withdraw methods with validation
    public boolean deposit(double amount) {
        if (amount <= 0 || !accountStatus.equals("Active")) {
            return false;
        } else {
            balance += amount;
            Transaction transaction = new Transaction(
                UUID.randomUUID().toString(),
                "EXTERNAL",
                accountNumber,
                amount,
                java.time.LocalDateTime.now(),
                TransactionType.DEPOSIT,
                "Deposit of " + amount
            );
            transactions.add(transaction);
            return true;
        }
        

    }
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance || !accountStatus.equals("Active")) {
            return false;
        } else {
            balance -= amount;
            Transaction transaction = new Transaction(
                UUID.randomUUID().toString(),
                accountNumber,
                "EXTERNAL",
                amount,
                java.time.LocalDateTime.now(),
                TransactionType.WITHDRAWAL,
                "Withdrawal of " + amount
            );
            transactions.add(transaction);
            return true;
        }
    }

}