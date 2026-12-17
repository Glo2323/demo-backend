package com.pluralsight.demo.internship.controller;

import com.pluralsight.demo.internship.model.Candidate;
import com.pluralsight.demo.internship.service.CandidateService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/candidates")
@CrossOrigin(origins = "*")
public class CandidateController {

    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    //one endpoint to get the candidates and Requestparams to change the behavior and filter
    @GetMapping
    public ResponseEntity<List<Candidate>> getAllCandidates(@RequestParam(required = false) String name,
                                                            @RequestParam(required = false) String fieldOfStudy) {
        List<Candidate> candidates = new ArrayList<>();
        if (name != null && fieldOfStudy != null) {
            candidates   = candidateService.findByNameAndFieldOfStudy(name, fieldOfStudy);

        }
        else if(name != null) {
            candidates   = candidateService.findByNameContaining(name);

        }
        else  if(fieldOfStudy != null) {
            candidates = candidateService.findByFieldOfStudyContaining(fieldOfStudy);
        }
        else{
            candidates   = candidateService.getAllCandidates();
        }
        return ResponseEntity.ok(candidates);
    }

    //this can get crazy because we wind up creating a bunch of endpoints just to filter
    @GetMapping("/name/{name}")
    public ResponseEntity<List<Candidate>> getCandidatesByName(@PathVariable("name") String name) {
        List<Candidate> candidates   = candidateService.findByNameContaining(name);
        return ResponseEntity.ok(candidates);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Candidate> getCandidateById(@PathVariable Long id) {
        Candidate candidate = candidateService.getCandidateById(id);
        return ResponseEntity.ok(candidate);
    }

    @PostMapping
    public ResponseEntity<Candidate> createCandidate(@RequestBody Candidate candidate) {
        try {
            Candidate created = candidateService.createCandidate(candidate);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Candidate> updateCandidate(
            @PathVariable Long id,
            @RequestBody Candidate candidate) {
        Candidate updated = candidateService.updateCandidate(id, candidate);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCandidate(@PathVariable Long id) {
        candidateService.deleteCandidate(id);
        return ResponseEntity.noContent().build();
    }

}
