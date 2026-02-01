package com.company.teamperformance.controller;

import com.company.teamperformance.model.PerformanceResponse;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/performance")
public class PerformanceController {

    @GetMapping
    public List<PerformanceResponse> getPerformance() {

        List<PerformanceResponse> list = new ArrayList<>();

        list.add(new PerformanceResponse("Vignesh", 5, "MEDIUM"));
        list.add(new PerformanceResponse("Arun", 3, "LOW"));
        list.add(new PerformanceResponse("Priya", 7, "HIGH"));

        return list;
    }
}
