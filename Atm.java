import java.util.Scanner;

public class Atm {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int balance = 10000;
        int choice;
        int amount;

        do {
            System.out.println("Current Balance: " + balance);
            System.out.println("If you want to Withdraw type 1");
            System.out.println("If you want to Exit, type 2");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice == 2) {
                System.out.println("Exiting.");
                break;
            }

            if (choice == 1) {
                System.out.print("Enter amount to withdraw: ");
                amount = sc.nextInt();

                // invalid amount was entered so typing
                if (amount <= 0) {
                    System.out.println("Invalid amount. Try again.");
                    continue;
                }

                // not enough money in account so
                if (amount > balance) {
                    System.out.println("Insufficient balance in account");
                    continue;
                }

                balance -= amount;
                System.out.println("Withdrawal successful ✔️");
                System.out.println("New balance: " + balance);

                // stop condition
                if (balance < 500) {
                    System.out.println("Balance below 500. ATM stoping.");
                    break;
                }
            }
            else {
                System.out.println("Invalid choice. Try 1 or 2.");
                continue;
            }

        } while (true);
    }
}