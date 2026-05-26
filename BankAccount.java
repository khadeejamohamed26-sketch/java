public class BankAccount {
    private int accountNumber;
    private double balance;

    BankAccount(int acc, double blnce) {
        accountNumber = acc;
        balance = blnce;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Invalid Balance");
        }
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {

        BankAccount b1 = new BankAccount(35905, 25000.00);

        System.out.println(b1.getAccountNumber());
        System.out.println(b1.getBalance());
    }
}