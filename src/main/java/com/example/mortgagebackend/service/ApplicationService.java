package com.example.mortgagebackend.service;

import com.example.mortgagebackend.entity.Application;
import com.example.mortgagebackend.repository.ApplicationRepository;
import com.example.mortgagebackend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private UserRepository userRepository;

    public Application submitApplication(Application application, Long userId) {
        application.setUser(userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found")));
        application.setStatus("PENDING");
        return applicationRepository.save(application);
    }

    public List<Application> listApplications(Long userId, String role) {
        if ("ADMIN".equals(role)) {
            return applicationRepository.findAll();
        }
        return applicationRepository.findByUserId(userId);
    }

    public Application updateApplication(Long id, String status) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        application.setStatus(status);
        return applicationRepository.save(application);
    }
}
