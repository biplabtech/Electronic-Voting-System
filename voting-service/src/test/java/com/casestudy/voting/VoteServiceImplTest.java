package com.casestudy.voting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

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
import com.casestudy.voting.service.impl.VoteServiceImpl;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class VoteServiceImplTest {

    @Mock
    private VoteRepository voteRepository;

    @Mock
    private VoterClient voterClient;

    @Mock
    private CandidateClient candidateClient;

    @InjectMocks
    private VoteServiceImpl voteService;

    @Test
    void shouldCastVote() {
        final VoteRequest request = new VoteRequest();
        request.setVoterId(1L);
        request.setCandidateId(2L);
        request.setElectionName("2026 General Election");

        final VoterClientResponse voter = new VoterClientResponse();
        voter.setId(1L);
        voter.setName("Nina");
        voter.setActive(true);

        final CandidateClientResponse candidate = new CandidateClientResponse();
        candidate.setId(2L);
        candidate.setName("Arjun");

        final Vote vote = new Vote();
        vote.setId(50L);
        vote.setVoterId(1L);
        vote.setCandidateId(2L);
        vote.setElectionName("2026 General Election");
        vote.setStatus("CAST");

        when(voterClient.getVoter(1L)).thenReturn(voter);
        when(candidateClient.getCandidate(2L)).thenReturn(candidate);
        when(voteRepository.save(any(Vote.class))).thenReturn(vote);

        final VoteResponse response = voteService.castVote(request);

        assertEquals("Nina", response.getVoterName());
        assertEquals("Arjun", response.getCandidateName());
    }

    @Test
    void shouldBlockDuplicateVote() {
        final VoteRequest request = new VoteRequest();
        request.setVoterId(1L);
        request.setCandidateId(2L);
        request.setElectionName("2026 General Election");

        when(voteRepository.findByVoterIdAndElectionName(1L, "2026 General Election"))
                .thenReturn(Optional.of(new Vote()));

        assertThrows(BusinessException.class, () -> voteService.castVote(request));
    }

    @Test
    void shouldThrowWhenVoteMissing() {
        when(voteRepository.findById(100L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> voteService.getVoteById(100L));
    }

    @Test
    void shouldDeleteVote() {
        final Vote vote = new Vote();
        vote.setId(3L);
        when(voteRepository.findById(3L)).thenReturn(Optional.of(vote));

        voteService.deleteVote(3L);

        verify(voteRepository).delete(vote);
    }
}
