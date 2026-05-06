package com.casestudy.voter.controller;

import com.casestudy.voter.dto.VoterResponse;
import com.casestudy.voter.service.VoterService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/internal/voters")
public class VoterInternalController {

    private final VoterService voterService;

    public VoterInternalController(final VoterService voterService) {
        this.voterService = voterService;
    }

    @GetMapping("/{id}")
    public VoterResponse getInternalVoter(@PathVariable("id") final Long id) {
        return voterService.getVoterById(id);
    }
}
