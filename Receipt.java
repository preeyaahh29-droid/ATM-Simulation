public class Receipt {

    public static void printReceipt(String transactionId,
                                    String accountNumber,
                                    String type,
                                    double amount,
                                    double balance,
                                    String status) {

        System.out.println("\n==============================");
        System.out.println("        ATM RECEIPT");
        System.out.println("==============================");
        System.out.println("Transaction ID : " + transactionId);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Type           : " + type);
        System.out.println("Amount         : ₹" + amount);
        System.out.println("Status         : " + status);
        System.out.println("Balance        : ₹" + balance);
        System.out.println("==============================\n");
    }
}
