package com.casestudy.voter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.casestudy.common.exception.ResourceNotFoundException;
import com.casestudy.voter.dto.VoterRequest;
import com.casestudy.voter.dto.VoterResponse;
import com.casestudy.voter.entity.Voter;
import com.casestudy.voter.repository.VoterRepository;
import com.casestudy.voter.service.impl.VoterServiceImpl;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class VoterServiceImplTest {

    @Mock
    private VoterRepository voterRepository;

    @InjectMocks
    private VoterServiceImpl voterService;

    @Test
    void shouldCreateVoter() {
        final VoterRequest request = new VoterRequest();
        request.setName("Rahul");
        request.setEmail("rahul@example.com");
        request.setPhone("9999999999");
        request.setAge(30);
        request.setActive(true);

        final Voter saved = new Voter();
        saved.setId(1L);
        saved.setName(request.getName());
        saved.setEmail(request.getEmail());
        saved.setPhone(request.getPhone());
        saved.setAge(request.getAge());
        saved.setActive(request.getActive());

        when(voterRepository.save(any(Voter.class))).thenReturn(saved);

        final VoterResponse response = voterService.createVoter(request);

        assertEquals(1L, response.getId());
        assertEquals("Rahul", response.getName());
    }

    @Test
    void shouldFetchVoterById() {
        final Voter voter = new Voter();
        voter.setId(10L);
        voter.setName("Asha");
        voter.setEmail("asha@example.com");
        voter.setPhone("8888888888");
        voter.setAge(28);
        voter.setActive(true);

        when(voterRepository.findById(10L)).thenReturn(Optional.of(voter));

        final VoterResponse response = voterService.getVoterById(10L);
        assertEquals("Asha", response.getName());
    }

    @Test
    void shouldThrowWhenVoterMissing() {
        when(voterRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> voterService.deleteVoter(99L));
    }

    @Test
    void shouldDeleteVoter() {
        final Voter voter = new Voter();
        voter.setId(4L);
        when(voterRepository.findById(4L)).thenReturn(Optional.of(voter));

        voterService.deleteVoter(4L);

        verify(voterRepository).delete(voter);
    }
}
