// Stores accounts in Hashmap.
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Bank {
    private final Map<String, BankAccount> accounts = new HashMap<>();
    private int nextAccountNumber = 1001;

    public BankAccount openAccount(String ownerName, BigDecimal initialBalance, String pin) {
        // TO DO
        // 1. build an account number like "ACC1001" from nextAccountNumber, then increase the counter
        // 2. create the BankAccount
        // 3. store it in the map with accounts.put(accountNumber, account)
        // 4. return it
    }

    public BankAccount findAccount(String accountNumber) throws AccountNotFoundException {
        // get it from the map; if the result is null, throw AccountNotFoundException
    }
}
