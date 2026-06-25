package com.app.service;

import com.app.model.RunPlan;
import com.app.model.RunPlanResponse;
import org.springframework.stereotype.Service;


/**
 * RunService is a service class that handles the execution of RunPlans.
 */
@Service
public class RunService {

    /**
     * Executes the given RunPlan.
     * @param runPlan The RunPlan to be executed.
     * @return RunPlanResponse indicating if the run is started successfully.
     */
    public RunPlanResponse run(RunPlan runPlan) {
        return new RunPlanResponse(false);
    }

}