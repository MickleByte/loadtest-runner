package com.app.controller;

import com.app.model.RunPlan;
import com.app.model.RunPlanResponse;
import com.app.service.RunService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RunControllerTest {

    @Mock
    RunService runService;

    @InjectMocks
    RunController runController;

    @Test
    void testExecuteRunPlanSuccess() {
        when(runService.run(any())).thenReturn(new RunPlanResponse(false));
        RunPlan runPlan = new RunPlan(1, 1);
        ResponseEntity<RunPlanResponse> result = runController.executeRunPlan(runPlan);
        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertNotNull(result.getBody());
    }

    @Test
    void testExecuteRunPlanNoRequestBody() {
        ResponseEntity<RunPlanResponse> result = runController.executeRunPlan(null);
        assertEquals(HttpStatus.BAD_REQUEST, result.getStatusCode());
        assertNull(result.getBody());
    }

}