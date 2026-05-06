package com.casestudy.voting.dto;

import java.time.LocalDateTime;

public class VoteResponse {

    private Long id;
    private Long voterId;
    private Long candidateId;
    private String electionName;
    private LocalDateTime votedAt;
    private String status;
    private String voterName;
    private String candidateName;

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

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

    public LocalDateTime getVotedAt() {
        return votedAt;
    }

    public void setVotedAt(final LocalDateTime votedAt) {
        this.votedAt = votedAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(final String status) {
        this.status = status;
    }

    public String getVoterName() {
        return voterName;
    }

    public void setVoterName(final String voterName) {
        this.voterName = voterName;
    }

    public String getCandidateName() {
        return candidateName;
    }

    public void setCandidateName(final String candidateName) {
        this.candidateName = candidateName;
    }
}
