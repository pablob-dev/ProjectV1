package org.pablo.core.repository;

import org.pablo.core.model.Account;

import java.math.BigDecimal;
import java.util.Optional;

public class InMemoryAccountRepository implements AccountRepository {
    private Account account;


    @Override
    public Optional<Account> find() {
        return Optional.ofNullable(account);
    }

    @Override
    public boolean save(Account account) {
        this.account = account;
        return true;
    }

    @Override
    public boolean deposit(BigDecimal amount) {
        if(account==null){
            return false;
        }
        if(account.balance() == null){
            account = new Account(amount);
            return true;
        }
        account = new Account(amount.add(account.balance()));
        return true;
    }

    @Override
    public boolean withdraw(BigDecimal amount) {
        if(account==null){return false;}
        account = new Account(account.balance().subtract(amount));
        return true;
    }
}
