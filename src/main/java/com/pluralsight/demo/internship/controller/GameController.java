package com.pluralsight.demo.internship.controller;

import com.pluralsight.demo.internship.model.Candidate;
import com.pluralsight.demo.internship.model.Game;
import com.pluralsight.demo.internship.service.CandidateService;
import com.pluralsight.demo.internship.service.GameService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/games")
@CrossOrigin(origins = "*")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping
    public ResponseEntity<List<Game>> getAllGames() {
        List<Game> games = gameService.getAllGames();
        return ResponseEntity.ok(games);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Game> getGameById(@PathVariable Long id) {

        return gameService.getGameById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/findbyname/{name}")
    public ResponseEntity<List<Game>>  getGameByName(@PathVariable String name) {
        List<Game> games = gameService.findByNameContaining(name);
        return ResponseEntity.ok(games);
    }
    @GetMapping("/findbydescription/{description}")
    public ResponseEntity<List<Game>>  getGameByDescription(@PathVariable String description) {
        List<Game> games = gameService.findByDescriptionContaining(description);
        return ResponseEntity.ok(games);
    }

}
