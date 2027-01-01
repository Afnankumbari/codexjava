import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class AccountDemo {
    static class Account {
        private long balance;
        Account() { this(0); }
        Account(long initial) {
            if (initial < 0) throw new IllegalArgumentException();
            balance = initial;
        }
        void withdraw(long amount) {
            if (amount <= 0 || amount > balance)
                throw new IllegalArgumentException("Invalid withdrawal");
            balance -= amount;
        }
        long balance() { return balance; }
    }
    public static void main(String[] args) {
        Account account = new Account(500);
        Account alias = account;
        alias.withdraw(120);
        try { account.withdraw(400); }
        catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
        System.out.println(account.balance());
    }
}
