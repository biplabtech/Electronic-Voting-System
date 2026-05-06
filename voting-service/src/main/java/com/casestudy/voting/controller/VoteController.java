package com.casestudy.voting.controller;

import com.casestudy.common.api.ApiResponse;
import com.casestudy.common.api.ApiResponseBuilder;
import com.casestudy.voting.dto.VoteRequest;
import com.casestudy.voting.dto.VoteResponse;
import com.casestudy.voting.service.VoteService;
import jakarta.validation.Valid;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/votes")
public class VoteController {

    private static final Logger LOGGER = LoggerFactory.getLogger(VoteController.class);

    private final VoteService voteService;

    public VoteController(final VoteService voteService) {
        this.voteService = voteService;
    }

    @PostMapping
    //@PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<ApiResponse<VoteResponse>> castVote(@Valid @RequestBody final VoteRequest request) {
        LOGGER.info("Cast vote API invoked");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseBuilder.success(HttpStatus.CREATED, "Vote cast successfully.",
                        voteService.castVote(request)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<ApiResponse<VoteResponse>> getVote(@PathVariable final Long id) {
        LOGGER.info("Get vote API invoked for {}", id);
        return ResponseEntity.ok(ApiResponseBuilder.success(HttpStatus.OK, "Vote fetched successfully.",
                voteService.getVoteById(id)));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<VoteResponse>>> getAllVotes() {
        LOGGER.info("Get all votes API invoked");
        return ResponseEntity.ok(ApiResponseBuilder.success(HttpStatus.OK, "Votes fetched successfully.",
                voteService.getAllVotes()));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteVote(@PathVariable final Long id) {
        LOGGER.info("Delete vote API invoked for {}", id);
        voteService.deleteVote(id);
        return ResponseEntity.ok(ApiResponseBuilder.success(HttpStatus.OK, "Vote deleted successfully."));
    }
}
