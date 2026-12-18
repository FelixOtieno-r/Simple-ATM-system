import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private BigDecimal balance;
    private final String pin;
    private final List<Transaction> history = new ArrayList<>();

    public BankAccount(BigDecimal initialBalance, String pin) {
        this.balance = initialBalance;
        this.pin = pin;
    }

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

    public boolean deposit(BigDecimal amount){
        if (!isValidAmount(amount)) {
            return false; // Invalid deposit amount
        }
        balance = balance.add(amount);
        history.add(new Transaction(TransactionType.DEPOSIT, amount, balance));
        return true;
    }

    public boolean withdraw (BigDecimal amount){
        if (!isValidAmount(amount)) {
            return false; // Invalid withdrawal amount
        }
        if (amount.compareTo(balance) > 0) {
            return false; // Insufficient funds
        }
        balance = balance.subtract(amount);
        history.add(new Transaction(TransactionType.WITHDRAWAL, amount, balance));
        return true;
      
    }

    public List<Transaction> getLastTransactions(int count){
        int start = Math.max(0, history.size() - count);
        return new ArrayList<>(history.subList(start, history.size())); // Outside code shouldn't modify the history
    }

}
