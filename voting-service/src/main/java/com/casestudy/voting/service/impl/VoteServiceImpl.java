package com.casestudy.voting.service.impl;

import com.casestudy.common.exception.BusinessException;
import com.casestudy.common.exception.ResourceNotFoundException;
import com.casestudy.voting.client.CandidateClient;
import com.casestudy.voting.client.VoterClient;
import com.casestudy.voting.dto.CandidateClientResponse;
import com.casestudy.voting.dto.VoteRequest;
import com.casestudy.voting.dto.VoteResponse;
import com.casestudy.voting.dto.VoterClientResponse;
import com.casestudy.voting.entity.Vote;
import com.casestudy.voting.repository.VoteRepository;
import com.casestudy.voting.service.VoteService;
import java.time.LocalDateTime;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class VoteServiceImpl implements VoteService {

    private static final Logger LOGGER = LoggerFactory.getLogger(VoteServiceImpl.class);

    private final VoteRepository voteRepository;
    private final VoterClient voterClient;
    private final CandidateClient candidateClient;

    public VoteServiceImpl(final VoteRepository voteRepository,
                           final VoterClient voterClient,
                           final CandidateClient candidateClient) {
        this.voteRepository = voteRepository;
        this.voterClient = voterClient;
        this.candidateClient = candidateClient;
    }

    @Override
    public VoteResponse castVote(final VoteRequest request) {
        LOGGER.info("Casting vote for voter {} in {}", request.getVoterId(), request.getElectionName());
        voteRepository.findByVoterIdAndElectionName(request.getVoterId(), request.getElectionName()).ifPresent(vote -> {
            throw new BusinessException("Voter has already voted in this election.");
        });

        final VoterClientResponse voter = voterClient.getVoter(request.getVoterId());
        if (!voter.isActive()) {
            throw new BusinessException("Inactive voter cannot cast a vote.");
        }

        final CandidateClientResponse candidate = candidateClient.getCandidate(request.getCandidateId());

        final Vote vote = new Vote();
        vote.setVoterId(voter.getId());
        vote.setCandidateId(candidate.getId());
        vote.setElectionName(request.getElectionName());
        vote.setVotedAt(LocalDateTime.now());
        vote.setStatus("CAST");

        return mapToResponse(voteRepository.save(vote), voter.getName(), candidate.getName());
    }

    @Override
    public VoteResponse getVoteById(final Long id) {
        LOGGER.info("Fetching vote {}", id);
        final Vote vote = voteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vote not found."));
        return enrich(vote);
    }

    @Override
    public List<VoteResponse> getAllVotes() {
        LOGGER.info("Fetching all votes");
        return voteRepository.findAll().stream().map(this::enrich).toList();
    }

    @Override
    public void deleteVote(final Long id) {
        LOGGER.info("Deleting vote {}", id);
        final Vote vote = voteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vote not found."));
        voteRepository.delete(vote);
    }

    private VoteResponse enrich(final Vote vote) {
        final VoterClientResponse voter = voterClient.getVoter(vote.getVoterId());
        final CandidateClientResponse candidate = candidateClient.getCandidate(vote.getCandidateId());
        return mapToResponse(vote, voter.getName(), candidate.getName());
    }

    private VoteResponse mapToResponse(final Vote vote, final String voterName, final String candidateName) {
        final VoteResponse response = new VoteResponse();
        response.setId(vote.getId());
        response.setVoterId(vote.getVoterId());
        response.setCandidateId(vote.getCandidateId());
        response.setElectionName(vote.getElectionName());
        response.setVotedAt(vote.getVotedAt());
        response.setStatus(vote.getStatus());
        response.setVoterName(voterName);
        response.setCandidateName(candidateName);
        return response;
    }
}
