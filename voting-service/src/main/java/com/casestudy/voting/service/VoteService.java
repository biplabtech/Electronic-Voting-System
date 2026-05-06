package com.casestudy.voting.service;

import com.casestudy.voting.dto.VoteRequest;
import com.casestudy.voting.dto.VoteResponse;
import java.util.List;

public interface VoteService {

    VoteResponse castVote(VoteRequest request);

    VoteResponse getVoteById(Long id);

    List<VoteResponse> getAllVotes();

    void deleteVote(Long id);
}
