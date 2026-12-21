package org.pablo.core.repository;

import org.pablo.core.model.Account;

import java.math.BigDecimal;
import java.util.Optional;

public interface AccountRepository {
    Optional<Account> find();
    boolean save(Account account);
    boolean deposit(BigDecimal amount);
    boolean withdraw(BigDecimal amount);

}
