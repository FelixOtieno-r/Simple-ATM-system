import java.math.BigDecimal;
import java.util.Scanner;
import java.util.List;



public class Main {
    


    // Validates and reads a BigDecimal amount from user input
    private static BigDecimal readAmount(Scanner input) {
        String text = input.nextLine().trim();
        
        try {
            return new BigDecimal(text);
        } catch (NumberFormatException e) {
            return null;
        }
    }


    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        Bank bank = new Bank();
        bank.openAccount("Alice",new BigDecimal("50000.00"), "1234");
        bank.openAccount("Brian",new BigDecimal("2000.00"), "4321");
        
        boolean authenticated = false;

        BankAccount account = null;

        System.out.println("Enter  your account number :");
        String accountNumber = input.nextLine().trim();
        try{
            account = bank.findAccount(accountNumber);
        }catch (AccountNotFoundException e) {
            System.out.println(e.getMessage());
            input.close();
            return; // Returns the account back to BankAccount account (which is null)
        }

        // Verify PIN with a maximum of 3 attempts
        for (int attempts = 3; attempts > 0; attempts --){
            System.out.println("Enter your 4-digit pin: ");
            String enteredPin = input.nextLine().trim();
            if (account.verifyPin(enteredPin)){
                authenticated = true;
                break;
            }
            System.out.println("Incorrect pin. Attempts remaining: " + (attempts - 1));
        }
        // If the user fails to authenticate after 3 attempts, exit the program. The ATM card is considered locked.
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
            System.out.println("4. Mini Statement");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice;

            if( input.hasNextInt()){
                choice = input.nextInt();
                input.nextLine(); 
            } else {
                System.out.println("Invalid input. Please enter a number between 1 and 5.");
                input.nextLine(); 
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("Your current balance is: KES " + account.getBalance());
                    break;

                case 2:
                    System.out.print("Enter the amount to deposit: ");
                    BigDecimal depositAmount = readAmount(input);
                    if (depositAmount == null) {
                        System.out.println("Invalid amount. Please enter a valid number.");
                    } else {
                       try {
                            account.deposit(depositAmount);
                            System.out.println("Deposited: KES " + depositAmount + ". New Balance: KES " + account.getBalance());
                       } catch (InvalidAmountException e) {
                           System.out.println("Deposit failed: " + e.getMessage());
                       }
                    }
                    break;

                case 3:
                    System.out.print("Enter the amount to withdraw: ");
                    BigDecimal withdrawAmount = readAmount(input);
                    if (withdrawAmount == null) {
                        System.out.println("Invalid amount. Please enter a valid number.");
                    } else {
                        try {
                            account.withdraw(withdrawAmount);
                            System.out.println("Withdrew: KES " + withdrawAmount + ". New Balance: KES " + account.getBalance());
                        } catch (InvalidAmountException e) {
                            System.out.println("Withdrawal failed: " + e.getMessage());
                        } catch (InsufficientFundsException e) {
                            System.out.println("Withdrawal failed: " + e.getMessage());
                        }
                    }
                    break;

                case 4:
                    System.out.println("        Transaction History     ");
                    List<Transaction> recent = account.getLastTransactions(5);
                    if (recent.isEmpty()){
                        System.out.println("No transactions yet.");
                    } else {
                        for (Transaction t: recent){
                            System.out.println(t);
                        }
                    }
                    break;

                case 5:
                    running = false;
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose a number between 1 and 5.");
            }
        }

        input.close();
    }
}
