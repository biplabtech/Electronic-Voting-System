package com.casestudy.voting.client;

import com.casestudy.voting.dto.CandidateClientResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "candidate-service")
public interface CandidateClient {

    @GetMapping("/api/internal/candidates/{id}")
    CandidateClientResponse getCandidate(@PathVariable("id") Long id);
}
