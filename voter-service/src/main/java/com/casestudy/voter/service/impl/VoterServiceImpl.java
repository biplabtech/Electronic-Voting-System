package com.casestudy.voter.service.impl;

import com.casestudy.common.exception.BusinessException;
import com.casestudy.common.exception.ResourceNotFoundException;
import com.casestudy.common.util.LogSanitizer;
import com.casestudy.voter.dto.VoterRequest;
import com.casestudy.voter.dto.VoterResponse;
import com.casestudy.voter.entity.Voter;
import com.casestudy.voter.repository.VoterRepository;
import com.casestudy.voter.service.VoterService;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class VoterServiceImpl implements VoterService {

    private static final Logger LOGGER = LoggerFactory.getLogger(VoterServiceImpl.class);

    private final VoterRepository voterRepository;

    public VoterServiceImpl(final VoterRepository voterRepository) {
        this.voterRepository = voterRepository;
    }

    @Override
    public VoterResponse createVoter(final VoterRequest request) {
        LOGGER.info("Creating voter for {}", LogSanitizer.maskEmail(request.getEmail()));
        voterRepository.findByEmail(request.getEmail()).ifPresent(voter -> {
            throw new BusinessException("Voter with email already exists.");
        });
        return mapToResponse(voterRepository.save(mapToEntity(new Voter(), request)));
    }

    @Override
    public VoterResponse updateVoter(final Long id, final VoterRequest request) {
        LOGGER.info("Updating voter {}", id);
        final Voter voter = voterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Voter not found."));
        return mapToResponse(voterRepository.save(mapToEntity(voter, request)));
    }

    @Override
    public VoterResponse getVoterById(final Long id) {
        LOGGER.info("Fetching voter {}", id);
        return mapToResponse(voterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Voter not found.")));
    }

    @Override
    public List<VoterResponse> getAllVoters() {
        LOGGER.info("Fetching all voters");
        return voterRepository.findAll().stream().map(this::mapToResponse).toList();
    }

    @Override
    public void deleteVoter(final Long id) {
        LOGGER.info("Deleting voter {}", id);
        final Voter voter = voterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Voter not found."));
        voterRepository.delete(voter);
    }

    private Voter mapToEntity(final Voter voter, final VoterRequest request) {
        voter.setName(request.getName());
        voter.setEmail(request.getEmail());
        voter.setPhone(request.getPhone());
        voter.setAge(request.getAge());
        voter.setActive(request.getActive());
        return voter;
    }

    private VoterResponse mapToResponse(final Voter voter) {
        final VoterResponse response = new VoterResponse();
        response.setId(voter.getId());
        response.setName(voter.getName());
        response.setEmail(voter.getEmail());
        response.setPhone(voter.getPhone());
        response.setAge(voter.getAge());
        response.setActive(voter.isActive());
        return response;
    }
}
