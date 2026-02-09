class BankAccount {
    String accountNumber;
    double balance;

    BankAccount(double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        this.balance = balance;
    }
}

public class balance{
    public static void main(String[] args) {
        try {
            BankAccount b = new BankAccount(-100);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}