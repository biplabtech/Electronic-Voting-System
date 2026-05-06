package com.casestudy.candidate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.casestudy.candidate.dto.CandidateRequest;
import com.casestudy.candidate.dto.CandidateResponse;
import com.casestudy.candidate.entity.Candidate;
import com.casestudy.candidate.repository.CandidateRepository;
import com.casestudy.candidate.service.impl.CandidateServiceImpl;
import com.casestudy.common.exception.ResourceNotFoundException;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CandidateServiceImplTest {

    @Mock
    private CandidateRepository candidateRepository;

    @InjectMocks
    private CandidateServiceImpl candidateService;

    @Test
    void shouldCreateCandidate() {
        final CandidateRequest request = new CandidateRequest();
        request.setName("Kiran");
        request.setParty("People First");
        request.setConstituency("North");
        request.setManifesto("Digital ballot modernization.");

        final Candidate candidate = new Candidate();
        candidate.setId(1L);
        candidate.setName(request.getName());
        candidate.setParty(request.getParty());
        candidate.setConstituency(request.getConstituency());
        candidate.setManifesto(request.getManifesto());

        when(candidateRepository.save(any(Candidate.class))).thenReturn(candidate);

        final CandidateResponse response = candidateService.createCandidate(request);
        assertEquals("Kiran", response.getName());
    }

    @Test
    void shouldFetchCandidate() {
        final Candidate candidate = new Candidate();
        candidate.setId(2L);
        candidate.setName("Meera");
        candidate.setParty("Reform");
        candidate.setConstituency("Central");
        candidate.setManifesto("Transparent elections.");

        when(candidateRepository.findById(2L)).thenReturn(Optional.of(candidate));

        final CandidateResponse response = candidateService.getCandidateById(2L);
        assertEquals("Reform", response.getParty());
    }

    @Test
    void shouldThrowWhenCandidateMissing() {
        when(candidateRepository.findById(5L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> candidateService.getCandidateById(5L));
    }

    @Test
    void shouldDeleteCandidate() {
        final Candidate candidate = new Candidate();
        candidate.setId(7L);
        when(candidateRepository.findById(7L)).thenReturn(Optional.of(candidate));

        candidateService.deleteCandidate(7L);

        verify(candidateRepository).delete(candidate);
    }
}
