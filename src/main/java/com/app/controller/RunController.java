package com.app.controller;

import com.app.model.RunPlan;
import com.app.model.RunPlanResponse;
import com.app.service.RunService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * RunController is a REST controller that handles requests related to executing run plans.
 */
@RestController
public class RunController {

    @Autowired
    private RunService runService;

    /**
     * Handles POST requests to the /run endpoint.
     * @param runPlan The RunPlan (indicating the desired RPS and duration of the run) received in the request body.
     * @return ResponseEntity containing the RunPlanResponse (indicating if the run is started successfully) and HTTP status 200 OK.
     */
    @PostMapping("/run")
    public ResponseEntity<RunPlanResponse> executeRunPlan(@RequestBody RunPlan runPlan) {
        if (runPlan == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        RunPlanResponse runPlanResponse = runService.run(runPlan);
        return new ResponseEntity<>(runPlanResponse, HttpStatus.OK);
    }

}