package org.pablo.core.model;

import java.math.BigDecimal;
import java.util.Objects;

public record Objective(String name, String description, BigDecimal goal,BigDecimal balance) {
    public Objective{
        Objects.requireNonNull(name, "name is null");
        Objects.requireNonNull(description, "description is null");
        Objects.requireNonNull(goal, "goal is null");
        if (balance.compareTo(BigDecimal.ZERO) < 0 || balance.compareTo(goal) > 0) {
            throw new IllegalArgumentException("Balance must be between zero and the goal");
        }

    }
}
