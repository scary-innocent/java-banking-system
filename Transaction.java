import java.time.LocalDateTime;

public class Transaction {
    private String transactionId;
    private String sourceAccountNumber;
    private String destinationAccountNumber;
    private double amount;
    private LocalDateTime timestamp;
    private TransactionType transactionType;
    private String description;

    public Transaction(String transactionId, String sourceAccountNumber, String destinationAccountNumber, double amount, LocalDateTime timestamp, TransactionType transactionType, String description) {
        this.transactionId = transactionId;
        this.sourceAccountNumber = sourceAccountNumber;
        this.destinationAccountNumber = destinationAccountNumber;
        this.amount = amount;
        this.timestamp = timestamp;
        this.transactionType = transactionType;
        this.description = description;
    }
    public String getTransactionId() {
        return transactionId;
    }
    public String getSourceAccountNumber() {
        return sourceAccountNumber;
    }
    public String getDestinationAccountNumber() {
        return destinationAccountNumber;
    }
    public double getAmount() {
        return amount;
    }
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    public TransactionType getTransactionType() {
        return transactionType;
    }
    public String getDescription() {
        return description;
    }

}
