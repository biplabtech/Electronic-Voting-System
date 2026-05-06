package com.casestudy.candidate.service.impl;

import com.casestudy.candidate.dto.CandidateRequest;
import com.casestudy.candidate.dto.CandidateResponse;
import com.casestudy.candidate.entity.Candidate;
import com.casestudy.candidate.repository.CandidateRepository;
import com.casestudy.candidate.service.CandidateService;
import com.casestudy.common.exception.ResourceNotFoundException;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class CandidateServiceImpl implements CandidateService {

    private static final Logger LOGGER = LoggerFactory.getLogger(CandidateServiceImpl.class);

    private final CandidateRepository candidateRepository;

    public CandidateServiceImpl(final CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    @Override
    public CandidateResponse createCandidate(final CandidateRequest request) {
        LOGGER.info("Creating candidate {}", request.getName());
        return mapToResponse(candidateRepository.save(mapToEntity(new Candidate(), request)));
    }

    @Override
    public CandidateResponse updateCandidate(final Long id, final CandidateRequest request) {
        LOGGER.info("Updating candidate {}", id);
        final Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found."));
        return mapToResponse(candidateRepository.save(mapToEntity(candidate, request)));
    }

    @Override
    public CandidateResponse getCandidateById(final Long id) {
        LOGGER.info("Fetching candidate {}", id);
        return mapToResponse(candidateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found.")));
    }

    @Override
    public List<CandidateResponse> getAllCandidates() {
        LOGGER.info("Fetching all candidates");
        return candidateRepository.findAll().stream().map(this::mapToResponse).toList();
    }

    @Override
    public void deleteCandidate(final Long id) {
        LOGGER.info("Deleting candidate {}", id);
        final Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found."));
        candidateRepository.delete(candidate);
    }

    private Candidate mapToEntity(final Candidate candidate, final CandidateRequest request) {
        candidate.setName(request.getName());
        candidate.setParty(request.getParty());
        candidate.setConstituency(request.getConstituency());
        candidate.setManifesto(request.getManifesto());
        return candidate;
    }

    private CandidateResponse mapToResponse(final Candidate candidate) {
        final CandidateResponse response = new CandidateResponse();
        response.setId(candidate.getId());
        response.setName(candidate.getName());
        response.setParty(candidate.getParty());
        response.setConstituency(candidate.getConstituency());
        response.setManifesto(candidate.getManifesto());
        return response;
    }
}
