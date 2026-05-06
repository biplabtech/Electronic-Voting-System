package com.casestudy.voting.repository;

import com.casestudy.voting.entity.Vote;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoteRepository extends JpaRepository<Vote, Long> {

    Optional<Vote> findByVoterIdAndElectionName(Long voterId, String electionName);
}
