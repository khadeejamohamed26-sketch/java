public class BankAccount {
    private double balance;
    private String pin;

    BankAccount(double balnce, String pi) {
        balance = balnce;
        pin = pi;

    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;

        } else {
            System.out.println("Balance must be grater than or equal 0");
        }

    }

    public boolean verifyPin(String inputPin) {
        return pin.equals(inputPin);
    }

}
