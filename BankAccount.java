import java.math.BigDecimal;
import java.math.RoundingMode;

public class BankAccount {
    private BigDecimal balance;
    final private String pin;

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
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return false; // Invalid deposit amount
        }
        balance = balance.add(amount).setScale(2, RoundingMode.HALF_UP);
        return true;
    }

    public boolean withdraw (BigDecimal amount){
        if (amount.compareTo(BigDecimal.ZERO) <= 0){
            return false; // Invalid withdrawal amount
        }
        if (amount.compareTo(balance) > 0) {
            return false; // Insufficient funds
        }
        balance = balance.subtract(amount).setScale(2, RoundingMode.HALF_UP);
        return true;
      
    }
}
