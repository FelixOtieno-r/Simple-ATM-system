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
                    System.out.printf("Your current balance is: $%.2f%n", account.getBalance());
                    break;
                case 2:
                    System.out.println("Enter the amount to deposit: ");
                    if (input.hasNextDouble()){
                        double depositAmount = input.nextDouble();
                        input.nextLine();

                        if (account.deposit(depositAmount)){
                            System.out.printf("Deposited: %.2f.New Balance: %.2f%n", depositAmount, account.getBalance());
                        }
                    } else {
                        System.out.println("Invalid amount. Please enter a valid number.");
                        input.nextLine(); // Consume invalid input
                    }
                    break;
                case 3:
                    System.out.println("Enter the amount to withdraw: ");
                    if (input.hasNextDouble()){
                        double withdrawAmount = input.nextDouble();
                        input.nextLine();

                        if (account.withdraw(withdrawAmount)){
                            System.out.printf("Withdrew: %.2f. New Balance: %.2f%n", withdrawAmount, account.getBalance());
                        }
                    } else {
                        System.out.println("Invalid amount. Please enter a valid number.");
                        input.nextLine(); // Consume invalid input
                    }
                    break;
                case 4:
                    running = false;
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose a number between 1 and 4.");
            }
        }

        input.close();
    }
}
