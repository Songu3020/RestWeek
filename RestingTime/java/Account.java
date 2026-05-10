package FinanceBank;
import java.math.BigDecimal;

public class Account {

    private BigDecimal balance = BigDecimal.ZERO;
    private String accountName;
    private String accountNumber;
    private String pin;

    public  Account (String accountName, String accountNumber, String pin){
        this.accountNumber = accountNumber;
        this.accountName = accountName;
        this.pin = pin;

    }
    public String getAccountNumber(){
        return accountNumber;
    }
    public void deposit(BigDecimal amount, String accountNumber, String name) {
        balance = balance.add(amount);
    }

    public void withdraw(BigDecimal amount, String accountName){
        balance = balance.subtract(amount);

    }
    public BigDecimal checkBalance(BigDecimal amount ){
        return balance;

    }

    public static class InsufficientFundsException extends RuntimeException {
        public  InsufficientFundsException(String message) {
            super(message);
        }
    }
}