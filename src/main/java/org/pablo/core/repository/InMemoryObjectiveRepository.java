package org.pablo.core.repository;

import org.pablo.core.model.Objective;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class InMemoryObjectiveRepository implements ObjectiveRepository{

    private final Map<Integer, Objective> objectives = new HashMap<Integer, Objective>();
    private int nextId =1;
    @Override
    public int add(Objective objective) {
        int id = nextId++;
        objectives.put(id, objective);
        return id;
    }

    @Override
    public boolean update(int id, Objective objective) {
        return objectives.replace(id, objective) != null;
    }

    @Override
    public Optional<Objective> findById(int id) {
        return Optional.ofNullable(objectives.get(id));
    }

    @Override
    public Map<Integer, Objective> findAll() {
        return Map.copyOf(objectives);
    }
}
