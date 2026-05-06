package com.casestudy.candidate.service;

import com.casestudy.candidate.dto.CandidateRequest;
import com.casestudy.candidate.dto.CandidateResponse;
import java.util.List;

public interface CandidateService {

    CandidateResponse createCandidate(CandidateRequest request);

    CandidateResponse updateCandidate(Long id, CandidateRequest request);

    CandidateResponse getCandidateById(Long id);

    List<CandidateResponse> getAllCandidates();

    void deleteCandidate(Long id);
}
