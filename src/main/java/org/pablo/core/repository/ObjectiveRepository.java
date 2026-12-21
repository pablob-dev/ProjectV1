package org.pablo.core.repository;

import org.pablo.core.model.Account;
import org.pablo.core.model.Objective;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;

public interface ObjectiveRepository {
    int add(Objective objective);
    boolean update(int id,Objective objective);
    Optional<Objective> findById(int id);
    Map<Integer,Objective> findAll();


}
