package com.company.teamperformance.model;

public class PerformanceResponse {

    private String employeeName;
    private int tasksCompleted;
    private String burnoutRisk;

    public PerformanceResponse(String employeeName, int tasksCompleted, String burnoutRisk) {
        this.employeeName = employeeName;
        this.tasksCompleted = tasksCompleted;
        this.burnoutRisk = burnoutRisk;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public int getTasksCompleted() {
        return tasksCompleted;
    }

    public String getBurnoutRisk() {
        return burnoutRisk;
    }
}
