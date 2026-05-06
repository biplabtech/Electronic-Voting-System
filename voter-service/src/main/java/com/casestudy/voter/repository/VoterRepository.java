package com.casestudy.voter.repository;

import com.casestudy.voter.entity.Voter;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoterRepository extends JpaRepository<Voter, Long> {

    Optional<Voter> findByEmail(String email);
}
