import java.io.Serializable;

public class BankAccount implements Serializable {
    private String name;
    private double balance; 
    private int pin;

    public BankAccount(String name, double balance, int pin) {
        this.name = name;
        this.balance = balance;
        this.pin = pin;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited $ " + amount);
    }

    public void withdraw(double amount) {
        if(amount <= balance && amount >= 0) {
            balance -= amount;
            System.out.println("Withdrew $ " + amount);
        } else {
            System.out.println("Invalid Amount. Try again.");
        }
    }
}


