package com.casestudy.voting.client;

import com.casestudy.voting.dto.VoterClientResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "voter-service")
public interface VoterClient {

    @GetMapping("/api/internal/voters/{id}")
    VoterClientResponse getVoter(@PathVariable("id") Long id);
}
