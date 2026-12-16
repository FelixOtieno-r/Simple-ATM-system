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

}
