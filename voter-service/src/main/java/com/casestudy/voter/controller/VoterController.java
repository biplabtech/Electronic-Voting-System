package com.casestudy.voter.controller;

import com.casestudy.common.api.ApiResponse;
import com.casestudy.common.api.ApiResponseBuilder;
import com.casestudy.voter.dto.VoterRequest;
import com.casestudy.voter.dto.VoterResponse;
import com.casestudy.voter.service.VoterService;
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
@RequestMapping("/api/voters")
public class VoterController {

    private static final Logger LOGGER = LoggerFactory.getLogger(VoterController.class);

    private final VoterService voterService;

    public VoterController(final VoterService voterService) {
        this.voterService = voterService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<VoterResponse>> createVoter(@Valid @RequestBody final VoterRequest request) {
        LOGGER.info("Create voter API invoked");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseBuilder.success(HttpStatus.CREATED, "Voter created successfully.",
                        voterService.createVoter(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<VoterResponse>> updateVoter(@PathVariable("id") final Long id,
                                                                  @Valid @RequestBody final VoterRequest request) {
        LOGGER.info("Update voter API invoked for {}", id);
        return ResponseEntity.ok(ApiResponseBuilder.success(HttpStatus.OK, "Voter updated successfully.",
                voterService.updateVoter(id, request)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<ApiResponse<VoterResponse>> getVoter(@PathVariable("id") final Long id) {
        LOGGER.info("Get voter API invoked for {}", id);
        return ResponseEntity.ok(ApiResponseBuilder.success(HttpStatus.OK, "Voter fetched successfully.",
                voterService.getVoterById(id)));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<ApiResponse<List<VoterResponse>>> getAllVoters() {
        LOGGER.info("Get all voters API invoked");
        return ResponseEntity.ok(ApiResponseBuilder.success(HttpStatus.OK, "Voters fetched successfully.",
                voterService.getAllVoters()));
    }

    @DeleteMapping("/{id}")
    //@PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteVoter(@PathVariable("id") final Long id) {
        LOGGER.info("Delete voter API invoked for {}", id);
        voterService.deleteVoter(id);
        return ResponseEntity.ok(ApiResponseBuilder.success(HttpStatus.OK, "Voter deleted successfully."));
    }
}
