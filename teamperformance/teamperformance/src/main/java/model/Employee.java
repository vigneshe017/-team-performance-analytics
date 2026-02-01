package com.company.teamperformance.model;

public class Employee {

    private int id;
    private String name;
    private String role;
    private int tasksCompleted;

    public Employee(int id, String name, String role, int tasksCompleted) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.tasksCompleted = tasksCompleted;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public int getTasksCompleted() {
        return tasksCompleted;
    }
}
