package com.casestudy.voter.service;

import com.casestudy.voter.dto.VoterRequest;
import com.casestudy.voter.dto.VoterResponse;
import java.util.List;

public interface VoterService {

    VoterResponse createVoter(VoterRequest request);

    VoterResponse updateVoter(Long id, VoterRequest request);

    VoterResponse getVoterById(Long id);

    List<VoterResponse> getAllVoters();

    void deleteVoter(Long id);
}
