class BankAccount{
    private double balance;

     public BankAccount(double balance) {
        this.balance = balance;  // this refers to current object
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= balance) balance -= amount;
    }
}

public class EncapsulationDemo {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount(5000);
        acc.deposit(1500);
        acc.withdraw(2000);
        System.out.println(acc.getBalance());
    }
}
