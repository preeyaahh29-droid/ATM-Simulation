import java.time.LocalDateTime;

public class Transaction {

    private String transactionId;
    private String accountNumber;
    private String type;
    private double amount;
    private String status;
    private LocalDateTime timestamp;

    public Transaction(String transactionId,
                       String accountNumber,
                       String type,
                       double amount,
                       String status) {

        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.status = status;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return transactionId + " | "
                + accountNumber + " | "
                + type + " | ₹"
                + amount + " | "
                + status + " | "
                + timestamp;
    }
}
