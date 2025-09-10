import java.util.*;
import java.io.*;

public class Bank {
    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<Integer, BankAccount> accounts = new HashMap<>();
        
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream("AccountData.dat"));
            accounts = (Map<Integer, BankAccount>) ois.readObject();
            ois.close();
        } catch(IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        System.out.println("Welcome to the Bank of Sam");

        while(true) {
            System.out.print("Do you have an account with us? Yes or No: ");
            String answer = scanner.nextLine();

            if(answer.toLowerCase().equals("yes")) {
                break;
            } else {
                System.out.print("Would you like to set up an account? Yes or No: ");
                String setup = scanner.nextLine();

                if(setup.toLowerCase().equals("yes")) {
                    System.out.print("Enter account holder name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter your initial balance: ");
                    double balance = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Enter a 4-digit number as your pin number: ");
                    int pin = scanner.nextInt();
                    scanner.nextLine();

                    BankAccount bankAccount = new BankAccount(name, balance, pin);
                    accounts.put(pin, bankAccount);
                    saveAccounts(accounts);
                    
                    System.out.println("Successfully created an account.");
                    System.out.println("Goodbye.");
                    return;
                } else if(setup.toLowerCase().equals("no")) { 
                    System.out.println("Goodbye.");
                    scanner.close();
                    return;
                } else {
                    System.out.println("Invalid Answer. Try Again.");
                }
            }
        } 

        System.out.print("Enter your pin number: ");
        int enteredPin = scanner.nextInt();
        scanner.nextLine();

        while(true) {
            if(accounts.get(enteredPin) == null) {
                System.out.println("Could not find account.");
                scanner.close();
                return;
            } else {
                break;
            }
        }
      
        int choice;

        do {
            BankAccount currentacc = accounts.get(enteredPin);

            System.out.println("Bank Menu: ");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money to Account");
            System.out.println("3. Withdraw Money from Account");
            System.out.println("4. Update your Pin Number");
            System.out.println("5. Terminate your account.");
            System.out.println("6. Exit.");
            System.out.print("Choose one of the 6 choices: ");

            choice = scanner.nextInt();

            switch(choice) {
                case 1: 
                    double currentBalance = currentacc.getBalance();
                    System.out.println("Current Balance: $ " + currentBalance);
                    break;
                case 2:
                    System.out.print("Enter the amount to deposit: ");
                    double deposit = scanner.nextDouble();
                    scanner.nextLine();

                    if(deposit > 0) {
                        currentacc.deposit(deposit);
                        saveAccounts(accounts);
                        break;
                    } else {
                        System.out.println("Invalid Amount. Try Again.");
                        break;
                    }
                case 3:
                    System.out.print("Enter the amount to withdraw: ");
                    double withdraw = scanner.nextDouble();
                    scanner.nextLine();

                    if(withdraw <= currentacc.getBalance() && withdraw >= 0) {
                        currentacc.withdraw(withdraw);
                        saveAccounts(accounts);
                        break;
                    } else {
                        System.out.println("Invalid Amount. Try Again");
                        break;
                    }
                case 4:
                    accounts.remove(enteredPin);
                    System.out.print("Enter your new pin number: ");
                    int newPin = scanner.nextInt();
                    enteredPin = newPin;
                    accounts.put(enteredPin, currentacc);
                    saveAccounts(accounts);
                    break;
                case 5:
                    accounts.remove(enteredPin);
                    saveAccounts(accounts);
                    System.out.println("Successfully removed bank account.");
                    return;
                case 6: 
                    System.out.println("Thank you for banking with us today.");
                    return;
                default:
                    System.out.println("Invalid Input. Try Again");
                    break;
            } 
        } while(choice != 6);

    scanner.close();
    }

    private static void saveAccounts(Map<Integer, BankAccount> accounts) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("AccountData.dat"));
            oos.writeObject(accounts);
            oos.close();
        } catch(IOException e) {
            e.printStackTrace();
        }
    } 
}