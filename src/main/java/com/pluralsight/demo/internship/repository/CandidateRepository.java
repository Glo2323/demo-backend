package com.pluralsight.demo.internship.repository;

import com.pluralsight.demo.internship.model.Candidate;
import com.pluralsight.demo.internship.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CandidateRepository extends JpaRepository<Candidate, Long> {
    // No custom queries yet
    List<Candidate> findByNameContaining(String name);

    List<Candidate> findByFieldOfStudyContaining(String fieldOfStudy);

    List<Candidate> findByNameAndFieldOfStudy(String name, String fieldOfStudy);
}
