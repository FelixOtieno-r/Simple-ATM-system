import java.math.BigDecimal;
import java.util.Scanner;


public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        BankAccount account = new BankAccount(new BigDecimal("50000.00"), "1234");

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
                input.nextLine(); 
            } else {
                System.out.println("Invalid input. Please enter a number between 1 and 4.");
                input.nextLine(); 
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.printf("Your current balance is: $%.2f%n", account.getBalance());
                    break;
                case 2:
                    System.out.print("Enter the amount to deposit: ");
                    if (input.hasNextDouble()){
                        BigDecimal depositAmount = new BigDecimal(input.nextLine());
                        input.nextLine();

                        if (account.deposit(depositAmount)){
                            System.out.printf("Deposited: %.2f.New Balance: %.2f%n", depositAmount, account.getBalance());
                        }
                    } else {
                        System.out.println("Invalid amount. Please enter a valid number.");
                        input.nextLine();
                    }
                    break;
                case 3:
                    System.out.print("Enter the amount to withdraw: ");
                    if (input.hasNextDouble()){
                        BigDecimal withdrawAmount = new BigDecimal(input.nextLine());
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
