package com.app.model;

public class RunPlan {

    private int targetRequestsPerSecond;

    private int durationInSeconds;

    public RunPlan() {
    }

    public RunPlan(int targetRequestsPerSecond, int durationInSeconds) {
        this.targetRequestsPerSecond = targetRequestsPerSecond;
        this.durationInSeconds = durationInSeconds;
    }

    public int getTargetRequestsPerSecond() {
        return targetRequestsPerSecond;
    }

    public void setTargetRequestsPerSecond(int targetRequestsPerSecond) {
        this.targetRequestsPerSecond = targetRequestsPerSecond;
    }

    public int getDurationInSeconds() {
        return durationInSeconds;
    }

    public void setDurationInSeconds(int durationInSeconds) {
        this.durationInSeconds = durationInSeconds;
    }
}