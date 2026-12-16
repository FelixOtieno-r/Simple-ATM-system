

public class BankAccount {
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
            return false; // Invalid deposit amount
        }
        balance += amount;
        return true;
    }
    
    public boolean withdraw (double amount){
        if ( amount <= 0){
            return false; // Invalid withdrawal amount
        }
        if (amount > balance) {
            return false; // Insufficient funds
        }
        balance -= amount;
        return true;
      
    }
}
