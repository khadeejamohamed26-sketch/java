public class BankApp {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount(8000.00, "5678");
        System.out.println("Current Balance: " + acc1.getBalance());

        acc1.setBalance(4500.00);
        System.out.println("Updated Balance: " + acc1.getBalance());

        acc1.setBalance(-1000);
        System.out.println("Balance after invalid update: " + acc1.getBalance());

        if (acc1.verifyPin("5678")) {
            System.out.println("Access Granted");
        } else {
            System.out.println("Access Denied");
        }

    }
}
