
package FinanceBank;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Bank {
    private String name;
    private BigDecimal balance = BigDecimal.ZERO;
    private List<Account> accounts = new ArrayList<>();


    public void deposit(BigDecimal amount, String accountNumber, String name) {
        if(balance.compareTo(amount)  <=0){
            throw new InvalidAmountException("Amount Must be Greater Than Zero");
        }
        balance = balance.add(amount);
    }

    public void withdraw(String pin, BigDecimal amount) {
        if(balance.compareTo(amount) > 0){
            throw new InsufficientFundsException("Insufficient Balance");
        }
        balance = balance.subtract(amount);
    }

    public void transfer(BigDecimal amount, String account, String pin) {
        balance = balance.subtract(amount);

    }
    public BigDecimal checkBalance( String account,String pin){
        return balance;

    }

    public Account registerCustomer(String account, String name, String pin){
        Account newAccount = new Account("Peter","2345","1234");
        accounts.add(newAccount);
        return newAccount;
    }

    public void removeAccount(String userAccount, String accountName){
        Account account = new Account("User Name","9131827382","`1234");
        for(Account acc: accounts){
            if(acc.equals(account)) {
                accounts.remove(account);
            }
        }

    }
    public Account findAccount(int userAccount){
        for(Account acc: accounts){
            if(acc.equals(userAccount)){
                return acc;
            }
        }
        return null;
    }


}



























