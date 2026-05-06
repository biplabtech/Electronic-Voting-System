package com.casestudy.candidate.controller;

import com.casestudy.candidate.dto.CandidateRequest;
import com.casestudy.candidate.dto.CandidateResponse;
import com.casestudy.candidate.service.CandidateService;
import com.casestudy.common.api.ApiResponse;
import com.casestudy.common.api.ApiResponseBuilder;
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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    private static final Logger LOGGER = LoggerFactory.getLogger(CandidateController.class);

    private final CandidateService candidateService;

    public CandidateController(final CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @PostMapping
    //@PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<CandidateResponse>> createCandidate(
            @Valid @RequestBody final CandidateRequest request) {
        LOGGER.info("Create candidate API invoked");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseBuilder.success(HttpStatus.CREATED, "Candidate created successfully.",
                        candidateService.createCandidate(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<CandidateResponse>> updateCandidate(@PathVariable("id") final Long id,
                                                                          @Valid @RequestBody final CandidateRequest request) {
        LOGGER.info("Update candidate API invoked for {}", id);
        return ResponseEntity.ok(ApiResponseBuilder.success(HttpStatus.OK, "Candidate updated successfully.",
                candidateService.updateCandidate(id, request)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<ApiResponse<CandidateResponse>> getCandidate(@PathVariable("id") final Long id) {
        LOGGER.info("Get candidate API invoked for {}", id);
        return ResponseEntity.ok(ApiResponseBuilder.success(HttpStatus.OK, "Candidate fetched successfully.",
                candidateService.getCandidateById(id)));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<ApiResponse<List<CandidateResponse>>> getAllCandidates() {
        LOGGER.info("Get all candidates API invoked");
        return ResponseEntity.ok(ApiResponseBuilder.success(HttpStatus.OK, "Candidates fetched successfully.",
                candidateService.getAllCandidates()));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteCandidate(@PathVariable("id") final Long id) {
        LOGGER.info("Delete candidate API invoked for {}", id);
        candidateService.deleteCandidate(id);
        return ResponseEntity.ok(ApiResponseBuilder.success(HttpStatus.OK, "Candidate deleted successfully."));
    }
}
