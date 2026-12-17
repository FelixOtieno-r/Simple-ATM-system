import java.math.BigDecimal;
import java.util.ArrayList;

public class Transaction {
    private String type;
    private BigDecimal amount;
    private BigDecimal balanceAfter;
    
    static ArrayList<Transaction> transactions = new ArrayList<>();


    public Transaction(String type, BigDecimal amount, BigDecimal balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }
    
    @Override
    public String toString() {
        return String.format("%-10s |Amount : %-10s |New Balance : %-10s", type, amount, balanceAfter);
    }

}