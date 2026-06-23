import java.util.ArrayList;
import java.util.Scanner;

public class ATM {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account account = new Account("ACC1001", "1234", 10000);
        ArrayList<Transaction> transactions = new ArrayList<>();

        System.out.println("===== WELCOME TO ATM =====");

        boolean loggedIn = false;

        for (int i = 0; i < 3; i++) {

            System.out.print("Enter PIN: ");
            String pin = sc.nextLine();

            if (account.validatePin(pin)) {
                loggedIn = true;
                break;
            }

            if (account.isLocked()) {
                return;
            }
        }

        if (!loggedIn) return;

        while (true) {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Balance Enquiry");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Available Balance: ₹" + account.getBalance());
                    break;

                case 2:

                    System.out.print("Enter deposit amount: ");
                    double dep = sc.nextDouble();

                    account.deposit(dep);

                    String depId = "TXN" + System.currentTimeMillis();

                    transactions.add(
                            new Transaction(
                                    depId,
                                    account.getAccountNumber(),
                                    "DEPOSIT",
                                    dep,
                                    "SUCCESS"
                            )
                    );

                    Receipt.printReceipt(
                            depId,
                            account.getAccountNumber(),
                            "DEPOSIT",
                            dep,
                            account.getBalance(),
                            "SUCCESS"
                    );

                    break;

                case 3:

                    System.out.print("Enter withdrawal amount: ");
                    double wd = sc.nextDouble();

                    String wdId = "TXN" + System.currentTimeMillis();

                    boolean success = account.withdraw(wd);

                    transactions.add(
                            new Transaction(
                                    wdId,
                                    account.getAccountNumber(),
                                    "WITHDRAW",
                                    wd,
                                    success ? "SUCCESS" : "FAILED"
                            )
                    );

                    if (success) {
                        Receipt.printReceipt(
                                wdId,
                                account.getAccountNumber(),
                                "WITHDRAW",
                                wd,
                                account.getBalance(),
                                "SUCCESS"
                        );
                    } else {
                        System.out.println("Transaction Failed.");
                    }

                    break;

                case 4:

                    System.out.println("\n===== TRANSACTION HISTORY =====");

                    if (transactions.isEmpty()) {
                        System.out.println("No transactions found.");
                    } else {
                        for (Transaction t : transactions) {
                            System.out.println(t);
                        }
                    }

                    break;

                case 5:
                    System.out.println("Thank you for using ATM!");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
