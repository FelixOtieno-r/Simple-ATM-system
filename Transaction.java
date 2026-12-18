import java.math.BigDecimal;
import java.util.ArrayList;

public class Transaction {
    /*final since Transaction history is a fact and cannot change, enum to allow no room for typos like "Depositt" */
    private final BigDecimal amount;
    private final BigDecimal balanceAfter;
    private final TransactionType type;
    
    static ArrayList<Transaction> transactions = new ArrayList<>();


    public Transaction(TransactionType type, BigDecimal amount, BigDecimal balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    // Getter methods
    public TransactionType getType(){
        return type;
    }
    public BigDecimal getAmount() {
        return amount;
    }
    public BigDecimal getBalanceAfter() {
        return balanceAfter;
    }
    
    @Override
    public String toString() {
        return String.format("%-10s |Amount : %-10s |New Balance : %-10s", type, amount, balanceAfter);
    }

}