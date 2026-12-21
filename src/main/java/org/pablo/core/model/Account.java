package org.pablo.core.model;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

public record Account(BigDecimal balance) {
    public Account {
        Objects.requireNonNull(balance);
        if(balance.compareTo(BigDecimal.ZERO)<0){
            throw new IllegalArgumentException("Balance must be greater than zero");
        }
    }
}
