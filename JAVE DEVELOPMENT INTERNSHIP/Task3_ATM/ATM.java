import java.util.Scanner;

public class ATM {

    private BankAccount account;
    private Scanner scanner;

    public ATM(BankAccount account) {
        this.account = account;
        scanner = new Scanner(System.in);
    }

    public void start() {

        int choice;

        System.out.println("=================================");
        System.out.println("          ATM MACHINE");
        System.out.println("=================================");

        do {
            System.out.println();
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Deposit Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    checkBalance();
                    break;

                case 2:
                    withdraw();
                    break;

                case 3:
                    deposit();
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 4);

        scanner.close();
    }

    public void checkBalance() {

        System.out.printf(
            "Current Balance: %.2f%n",
            account.getBalance()
        );
    }

    public void withdraw() {

        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();

        if (account.withdraw(amount)) {
            System.out.printf(
                "Withdrawal successful! Amount: %.2f%n",
                amount
            );
            checkBalance();
        } else {
            System.out.println(
                "Withdrawal failed. Check the amount and available balance."
            );
        }
    }

    public void deposit() {

        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();

        if (account.deposit(amount)) {
            System.out.printf(
                "Deposit successful! Amount: %.2f%n",
                amount
            );
            checkBalance();
        } else {
            System.out.println(
                "Deposit failed. Please enter a valid amount."
            );
        }
    }

    public static void main(String[] args) {

        BankAccount account = new BankAccount(1000.00);

        ATM atm = new ATM(account);

        atm.start();
    }
}