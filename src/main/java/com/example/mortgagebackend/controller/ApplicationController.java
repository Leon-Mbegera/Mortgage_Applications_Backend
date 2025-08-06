package com.example.mortgagebackend.controller;

import com.example.mortgagebackend.entity.Application;
import com.example.mortgagebackend.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @PostMapping
    public ResponseEntity<Application> submitApplication(@RequestBody Application application, @RequestParam Long userId) {
        Application savedApplication = applicationService.submitApplication(application, userId);
        return ResponseEntity.ok(savedApplication);
    }

    @GetMapping
    public ResponseEntity<List<Application>> listApplications(@RequestParam Long userId, @RequestParam String role) {
        List<Application> applications = applicationService.listApplications(userId, role);
        return ResponseEntity.ok(applications);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Application> updateApplication(@PathVariable Long id, @RequestParam String status) {
        Application updatedApplication = applicationService.updateApplication(id, status);
        return ResponseEntity.ok(updatedApplication);
    }
}
