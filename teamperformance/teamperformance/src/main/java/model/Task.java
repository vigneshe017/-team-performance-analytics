package com.company.teamperformance.model;

public class Task {

    private int taskId;
    private String taskName;
    private String assignedTo;
    private String status;

    public Task(int taskId, String taskName, String assignedTo, String status) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.assignedTo = assignedTo;
        this.status = status;
    }

    public int getTaskId() {
        return taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public String getStatus() {
        return status;
    }
}
