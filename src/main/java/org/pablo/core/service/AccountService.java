package org.pablo.core.service;

import org.pablo.core.model.Account;
import org.pablo.core.repository.AccountRepository;

import java.math.BigDecimal;
import java.util.Objects;

public class AccountService {
    private AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public boolean createAccount(BigDecimal balance) {
        Objects.requireNonNull(balance);

        if (balance.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        if (accountRepository.find().isPresent()) {
            return false;
        }
        return accountRepository.save(new Account(balance));
    }
    public boolean saveMoney(BigDecimal amount) {
        Objects.requireNonNull(amount);

        if(amount.compareTo(BigDecimal.ZERO) <=0) {
            return false;
        }

        return accountRepository.deposit(amount);
    }

    public boolean withdraw(BigDecimal amount) {
        Objects.requireNonNull(amount);
        if(amount.compareTo(BigDecimal.ZERO) <=0) {
            return false;
        }
        Account account = accountRepository.find().orElseThrow();
        if(amount.compareTo(account.balance()) <=0 ) {
            return accountRepository.withdraw(amount);
        }
        return false;
    }
}
