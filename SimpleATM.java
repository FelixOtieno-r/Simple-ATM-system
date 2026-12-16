import java.util.Scanner;

class BankAccount {
    private double balance;
    private String pin;

    public BankAccount(double initialBalance, String pin) {
        this.balance = initialBalance;
        this.pin = pin;
    }

    public boolean verifyPin(String inputPin) {
        return this.pin.equals(inputPin);
    }

    public double getBalance(){
        return balance;
    }

    public boolean deposit(double amount){
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
            return false;
        }
        balance += amount;
        return true;
    }
    
    public boolean withdraw (double amount){
        if ( amount <= 0){
            System.out.println("Withrawal amount must be greater than zero");
            return false;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds.");
            return false;
        }
        balance -= amount;
        return true;
      
    }
}

public class SimpleATM {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        BankAccount account = new BankAccount(50000, "1234");

        boolean authenticated = false;
        for (int attempts = 3; attempts > 0; attempts --){
            System.out.println("Enter your 4-digit pin: ");
            String enteredPin = input.nextLine().trim();
            if (account.verifyPin(enteredPin)){
                authenticated = true;
                break;
            }
            System.out.println("Incorrect pin. Attempts remaining: " + (attempts - 1));
        }
        
        if (!authenticated){
            System.out.println("Too many incorrect attempts. Card locked.");
            input.close();
            return;
        }

        boolean running = true;
        while( running ){
            System.out.println("\n      ATM Menu        ");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice;

            if( input.hasNextInt()){
                choice = input.nextInt();
                input.nextLine(); // Consume newline
            } else {
                System.out.println("Invalid input. Please enter a number between 1 and 4.");
                input.nextLine(); // Consume invalid input
                continue;
            }

            switch (choice) {
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Invalid option. Please choose a number between 1 and 4.");
            }
        }
        
        input.close();
    }
}
