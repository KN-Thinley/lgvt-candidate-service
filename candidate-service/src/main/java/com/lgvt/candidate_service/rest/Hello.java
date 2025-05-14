package com.lgvt.candidate_service.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lgvt.candidate_service.service.CandidateService;

@RestController
public class Hello {
    @Autowired
    private CandidateService candidateService;

    @GetMapping("/hello")
    public String sayHello() {
        return candidateService.hello();
    }
}
