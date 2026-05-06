package com.casestudy.candidate.controller;

import com.casestudy.candidate.dto.CandidateResponse;
import com.casestudy.candidate.service.CandidateService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/internal/candidates")
public class CandidateInternalController {

    private final CandidateService candidateService;

    public CandidateInternalController(final CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @GetMapping("/{id}")
    public CandidateResponse getInternalCandidate(@PathVariable("id") final Long id) {
        return candidateService.getCandidateById(id);
    }
}
