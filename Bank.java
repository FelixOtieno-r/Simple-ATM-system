// Stores accounts in Hashmap.
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Bank {
    private final Map<String, BankAccount> accounts = new HashMap<>();
    private int nextAccountNumber = 1001;

    public BankAccount openAccount(String ownerName, BigDecimal initialBalance, String pin) {
        String accountNumber = "ACC" + nextAccountNumber++;
        BankAccount account = new BankAccount(accountNumber, ownerName, initialBalance, pin);
        accounts.put(accountNumber, account);
        return account;
    }

    public BankAccount findAccount(String accountNumber) throws AccountNotFoundException {
        // get it from the map; if the result is null, throw AccountNotFoundException
        BankAccount account = accounts.get(accountNumber);
        if (account == null) {
            throw new AccountNotFoundException("Account not found " + accountNumber);
        }
        return account;
    }
}
