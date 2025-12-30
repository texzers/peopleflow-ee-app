package com.texezer.PeopleFlow.Repo;

import com.texezer.PeopleFlow.Entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface CandidateRepo extends JpaRepository<Candidate, Integer> {
    Optional<Candidate> findByEmail(String email);

    void deleteByEmail(String email);
}
