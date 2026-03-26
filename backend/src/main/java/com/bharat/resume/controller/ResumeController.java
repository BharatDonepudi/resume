package com.bharat.resume.controller;

import com.bharat.resume.model.Resume;
import com.bharat.resume.service.ResumeService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class ResumeController {

    private final ResumeService resumeService;

    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    @GetMapping({"/resume", "/api/resume"})
    public Resume getResume() {
        return resumeService.getResume();
    }
}
