package com.app.model;

public class RunPlanResponse {

    public RunPlanResponse(boolean inProgress) {
        this.inProgress = inProgress;
    }

    private boolean inProgress;

    public boolean isInProgress() {
        return inProgress;
    }

    public void setInProgress(boolean inProgress) {
        this.inProgress = inProgress;
    }
}