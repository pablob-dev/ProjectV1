package org.pablo.core.service;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.pablo.core.repository.InMemoryAccountRepository;

class AccountServiceTest {
    private InMemoryAccountRepository repository;
    private AccountService service;

    //Automatizing tests for my classes
    
    @BeforeEach
    void setUp() {
        repository = new InMemoryAccountRepository();
        service = new AccountService(repository);
    }

    private static BigDecimal money(String value) {
        return new BigDecimal(value);
    }

    private BigDecimal balance() {
        return repository.find().orElseThrow().balance();
    }

    @Test
    void createsAccount() {
        assertTrue(service.createAccount(money("100")));
        assertEquals(money("100"), balance());
    }

    @Test
    void createsAccountWithZero() {
        assertTrue(service.createAccount(BigDecimal.ZERO));
        assertEquals(BigDecimal.ZERO, balance());
    }

    @Test
    void rejectsNegativeStartingBalance() {
        assertFalse(service.createAccount(money("-1")));
        assertTrue(repository.find().isEmpty());
    }

    @Test
    void rejectsSecondAccount() {
        service.createAccount(money("100"));

        assertFalse(service.createAccount(money("500")));
        assertEquals(money("100"), balance());
    }

    @Test
    void deposits() {
        service.createAccount(money("100"));

        assertTrue(service.saveMoney(money("50")));
        assertEquals(money("150"), balance());
    }

    @Test
    void rejectsInvalidDeposits() {
        service.createAccount(money("100"));

        assertFalse(service.saveMoney(BigDecimal.ZERO));
        assertFalse(service.saveMoney(money("-1")));
        assertEquals(money("100"), balance());
    }

    @Test
    void cannotDepositWithoutAccount() {
        assertFalse(service.saveMoney(money("50")));
    }

    @Test
    void withdrawsOnlyTheAmount() {
        service.createAccount(money("100"));

        assertTrue(service.withdraw(money("30")));
        assertEquals(money("70"), balance());
    }

    @Test
    void withdrawsWholeBalance() {
        service.createAccount(money("100"));

        assertTrue(service.withdraw(money("100")));
        assertEquals(BigDecimal.ZERO, balance());
    }

    @Test
    void rejectsOverdraw() {
        service.createAccount(money("100"));

        assertFalse(service.withdraw(money("101")));
        assertEquals(money("100"), balance());
    }

    @Test
    void rejectsInvalidWithdrawals() {
        service.createAccount(money("100"));

        assertFalse(service.withdraw(BigDecimal.ZERO));
        assertFalse(service.withdraw(money("-1")));
        assertEquals(money("100"), balance());
    }

    @Test
    void withdrawWithoutAccountThrows() {
        assertThrows(NoSuchElementException.class,
                () -> service.withdraw(money("10")));
    }
}