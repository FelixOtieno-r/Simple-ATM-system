import java.math.BigDecimal;
import java.math.RoundingMode;
///import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private BigDecimal balance;
    private final String pin;
    private final List<Transaction> history = new ArrayList<>();
    ///public final String accountNumber;
   
    public BankAccount(BigDecimal initialBalance, String pin) {
        // Ensure the initial balance is not negative.
        if (initialBalance == null || initialBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.balance = initialBalance.setScale(2, RoundingMode.HALF_UP); // Ensure two decimal places
        this.pin = pin;
        ///this.accountNumber = generateAccountNumber(10); // Generate a 10-digit account number
    }

    /* private String generateAccountNumber(int length) {
        // Generate a random account number of the specified length
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            int digit = new SecureRandom().nextInt(10); // Random digit between 0 and 9
            sb.append(digit);  
        }
        return sb.toString();
    } */

    public boolean verifyPin(String inputPin) {
        return this.pin.equals(inputPin);
    }

    public static boolean isValidAmount(BigDecimal amount){
        return amount != null 
            && amount.compareTo(BigDecimal.ZERO) > 0 
            && amount.stripTrailingZeros().scale() <= 2;

    }

    public BigDecimal getBalance(){
        return balance;
    }

    public void deposit(BigDecimal amount) throws InvalidAmountException {
        if (!isValidAmount(amount)) {
            throw new InvalidAmountException("Invalid deposit amount.");
        }
        balance = balance.add(amount);
        history.add(new Transaction(TransactionType.DEPOSIT, amount, balance));
    }

    public void withdraw (BigDecimal amount) throws InvalidAmountException, InsufficientFundsException {
        if (!isValidAmount(amount)) {
            throw new InvalidAmountException("Invalid withdrawal amount.");
        }
        // checks if the amount is more than the balance.
        if (amount.compareTo(balance) > 0) {
            throw new InsufficientFundsException("Insufficient funds for withdrawal.");
        }
        balance = balance.subtract(amount);
        history.add(new Transaction(TransactionType.WITHDRAWAL, amount, balance));      
    }

    /* public void transfer(BigDecimal amount, BankAccount receiver) throws InvalidAmountException, InsufficientFundsException{
        if (!isValidAmount(amount)) {
            throw new InvalidAmountException("Invalid transfer amount.");
        }
        if (amount.compareTo(balance) > 0) {
            throw new InsufficientFundsException("Insufficient funds for transfer.");
        }
        balance = balance.subtract(amount);
        history.add(new Transaction(TransactionType.TRANSFER, amount, balance));
    } */

    public List<Transaction> getLastTransactions(int count){
        int start = Math.max(0, history.size() - count);
        return new ArrayList<>(history.subList(start, history.size())); // Outside code shouldn't modify the history
    }

}
