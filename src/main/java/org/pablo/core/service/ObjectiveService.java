package org.pablo.core.service;

import org.pablo.core.exceptions.InvalidObjectiveException;
import org.pablo.core.model.Objective;
import org.pablo.core.repository.ObjectiveRepository;

import java.math.BigDecimal;

public class ObjectiveService {
    private final ObjectiveRepository objectives;

    public ObjectiveService(ObjectiveRepository objectives) {
        this.objectives = objectives;
    }

    public int createObjective(String name, String description, BigDecimal goal){
        if(name==null||description==null||goal==null){
            throw new InvalidObjectiveException("Invalid Objective Exception");
        }
        if(name.isBlank()){
            throw new InvalidObjectiveException("Invalid Objective Exception");
        }
        if(goal.compareTo(BigDecimal.ZERO)<=0){
            throw new InvalidObjectiveException("Invalid Objective Exception");
        }

        return objectives.add(new Objective(name,description,goal,BigDecimal.ZERO));

    }
}
