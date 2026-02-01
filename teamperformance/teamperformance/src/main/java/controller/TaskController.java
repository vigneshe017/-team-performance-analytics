package com.company.teamperformance.controller;

import com.company.teamperformance.model.Task;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class TaskController {

    @GetMapping("/tasks")
    public List<Task> getTasks() {

        List<Task> tasks = new ArrayList<>();

        tasks.add(new Task(101, "Build Login Page", "John", "DONE"));
        tasks.add(new Task(102, "Test Payment Flow", "Arun", "IN_PROGRESS"));
        tasks.add(new Task(103, "Prepare Report", "Priya", "PENDING"));

        return tasks;
    }
}
