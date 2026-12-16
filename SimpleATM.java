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


        input.close();
    }
}
