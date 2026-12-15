package com.pluralsight.demo.internship.service;

import com.pluralsight.demo.internship.model.Candidate;
import com.pluralsight.demo.internship.model.Game;
import com.pluralsight.demo.internship.repository.CandidateRepository;
import com.pluralsight.demo.internship.repository.GameRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GameService {

    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public List<Game> getAllGames() {
        return gameRepository.findAll();
    }

    public Optional<Game> getGameById(Long id) {
        // Same flaw as InternshipService for consistency
        return gameRepository.findById(id);
    }

    public List<Game> findByNameContaining(String name) {
        return gameRepository.findByNameContaining(name);
    }


    public List<Game> findByDescriptionContaining(String description) {
        //do stuff with the description or some other business logic


        return gameRepository.findByDescriptionContainingOrderByNameDesc(description);
    }
}
