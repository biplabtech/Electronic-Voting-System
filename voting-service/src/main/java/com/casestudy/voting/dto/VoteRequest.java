package com.casestudy.voting.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class VoteRequest {

    @NotNull(message = "Voter id is required.")
    private Long voterId;

    @NotNull(message = "Candidate id is required.")
    private Long candidateId;

    @NotBlank(message = "Election name is required.")
    private String electionName;

    public Long getVoterId() {
        return voterId;
    }

    public void setVoterId(final Long voterId) {
        this.voterId = voterId;
    }

    public Long getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(final Long candidateId) {
        this.candidateId = candidateId;
    }

    public String getElectionName() {
        return electionName;
    }

    public void setElectionName(final String electionName) {
        this.electionName = electionName;
    }
}
