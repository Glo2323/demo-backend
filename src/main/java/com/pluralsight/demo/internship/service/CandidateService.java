package com.pluralsight.demo.internship.service;

import com.pluralsight.demo.internship.model.Candidate;
import com.pluralsight.demo.internship.repository.CandidateRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;

    public CandidateService(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    public List<Candidate> findByNameContaining(String name) {
//        return candidateRepository.findAll()
//                .stream()
//                .filter(candidate -> candidate.getName().contains(name))
//                .toList();

        return candidateRepository.findByNameContaining(name);
    }

    public List<Candidate> findByFieldOfStudyContaining(String fieldOfStudy) {
        return candidateRepository.findByFieldOfStudyContaining(fieldOfStudy);
    }

    public List<Candidate> findByNameAndFieldOfStudy(String name, String fieldOfStudy) {
        return candidateRepository.findByNameAndFieldOfStudy(name, fieldOfStudy);
    }

    public Candidate getCandidateById(Long id) {
        // Same flaw as InternshipService for consistency
        return candidateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidate not found with id: " + id));
    }

    public Candidate createCandidate(Candidate candidate) {
        return candidateRepository.save(candidate);
    }

    public Candidate updateCandidate(Long id, Candidate updatedCandidate) {
        Candidate existing = getCandidateById(id);
        if(updatedCandidate.getName() != null) {
            existing.setName(updatedCandidate.getName());
        }
        if(updatedCandidate.getEmail() != null) {
            existing.setName(updatedCandidate.getName());
        }
        if(updatedCandidate.getFieldOfStudy() != null){
            existing.setFieldOfStudy(updatedCandidate.getFieldOfStudy());
        }

        return candidateRepository.save(existing);
    }

    public void deleteCandidate(Long id) {
        candidateRepository.deleteById(id);
    }
}
